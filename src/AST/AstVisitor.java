
import AST.Component.*;// صيري استخدمي هاد ;)
import AST.Expression.*;
import AST.Expression.Enums.ImportType;
import AST.Node;
import AST.Program;
import AST.Value.*;
import AST.Value.Generic.*;
import AST.Value.HtmlTags.*;
import AST.Value.HtmlTags.attribute.*;
import AST.Variables.Enums.VarStoreType;
import AST.Variables.VariableName;
import Symbol.SymbolTable;
import org.antlr.v4.runtime.ANTLRFileStream;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.TerminalNodeImpl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class AstVisitor extends AngularParserBaseVisitor<Node> {

    public static void main(String[] args) throws IOException {

        CharStream charStream = new ANTLRFileStream("src/test/ex.txt");
        AngularLexer lexer = new AngularLexer(charStream);
        CommonTokenStream tokenStream = new CommonTokenStream(lexer);
        AngularParser parser = new AngularParser(tokenStream);
        AstVisitor visitor = new AstVisitor();
        Program program = visitor.visitProg(parser.prog());
        SymbolTable namingTable = SymbolTable.getNaming();
        SymbolTable functionTable = SymbolTable.getFunction();
        SymbolTable ngIfTable = SymbolTable.getNgIfTable();
        SymbolTable ngForTable = SymbolTable.getNgForTable();
        try {
            namingTable.add(program);
            namingTable.check(program);

            ngIfTable.add(program);
            ngForTable.add(program);


            functionTable.add(program);
            functionTable.check(program);
            program.codeGeneration();
        }  catch (Exception e) {
            System.out.println(e);
            //throw new RuntimeException(e);
        }

    }

    @Override
    public Styles visitStyles(AngularParser.StylesContext ctx) {

        return new Styles(unquote(ctx.SingleQuote().getText()));
    }

    @Override
    public Program visitProg(AngularParser.ProgContext ctx) {
        List<Expression> expressions = new ArrayList<>();


        for (var x : ctx.expression()) {
            expressions.add(visitExpression(x));
        }

        Program program = new Program(expressions);

        return program;
    }


    public Expression visitExpression(AngularParser.ExpressionContext ctx) {

        if (ctx instanceof AngularParser.ImportContext) {

            return visitImport((AngularParser.ImportContext) ctx);
        } else if (ctx instanceof AngularParser.InterfaceDeclContext) {

            return visitInterfaceDecl((AngularParser.InterfaceDeclContext) ctx);
        } else if (ctx instanceof AngularParser.ComponentContext) {

            return visitComponent((AngularParser.ComponentContext) ctx);
        } else if (ctx instanceof AngularParser.ClassContext) {

            return visitClass((AngularParser.ClassContext) ctx);
        } else if (ctx instanceof AngularParser.GenericContext) {
            return  visitGeneric((AngularParser.GenericContext) ctx);
        }

        return null;
    }

    @Override
    public Import visitImport(AngularParser.ImportContext ctx) {
        return visitImportStatement(ctx.importStatement());
    }

    @Override
    public Interface visitInterfaceDecl(AngularParser.InterfaceDeclContext ctx) {
        Interface itrf = new Interface();

        itrf.setId(ctx.interface_().ID().getText());

        List<VariableName> varNames = new ArrayList<>();

        for (AngularParser.VariableNamingContext x : ctx.interface_().variableNaming()) {
            varNames.add(visitVariableNaming(x));
        }

        itrf.setVariableNameList(varNames);

        return itrf;
    }

    @Override
    public Component visitComponent(AngularParser.ComponentContext ctx) {
        return visitComponentDeclaration(ctx.componentDeclaration());
    }

    @Override
    public Value visitThisDotValue(AngularParser.ThisDotValueContext ctx) {

        return visitValue(ctx.value());
    }

    @Override
    public NgModelAttribute visitNgModelAttribute(AngularParser.NgModelAttributeContext ctx) {
        return new NgModelAttribute(ctx.ID().getText());
    }

    @Override
    public Component visitComponentDeclaration(AngularParser.ComponentDeclarationContext ctx) {
        Component component = new Component();

        for(var info : ctx.componentInfo()){
            component.addComponentInfoToList((ComponentInfo) visit(info));
        }

        return component;
    }

    @Override
    public Selector visitSelect(AngularParser.SelectContext ctx) {
        return new Selector(unquote(ctx.SingleQuote().getText()));
    }

    @Override
    public TemplateHtml visitTemp(AngularParser.TempContext ctx) {
        List<HtmlTags> tags = new ArrayList<>();
        for(var html : ctx.htmlTags()){
            tags.add((HtmlTags) visit(html));
        }
        return new TemplateHtml(tags);
    }

    @Override
    public PairedTag visitPairedTag(AngularParser.PairedTagContext ctx) {
        List<HtmlTags> tags = new ArrayList<>();
        OpenTag openTag = (OpenTag) visit(ctx.openTag());
        CloseTag closeTag = (CloseTag) visit(ctx.closeTag());
        for(var tag:ctx.htmlTags()){
            tags.add((HtmlTags) visit(tag));
        }
        return new PairedTag(openTag,closeTag,tags);
    }

    @Override
    public OpenTag visitOpenTag(AngularParser.OpenTagContext ctx) {
        List<Attribute> attributes = new ArrayList<>();
        for(var att : ctx.attribute()){
            attributes.add((Attribute) visit(att));
        }
        return new OpenTag(ctx.ID().getText(),attributes);
    }

    @Override
    public CloseTag visitCloseTag(AngularParser.CloseTagContext ctx) {
        return new CloseTag(ctx.ID().getText());
    }

    @Override
    public SelfClosingTag visitSelfClosingTag(AngularParser.SelfClosingTagContext ctx) {
        List<Attribute> attributes = new ArrayList<>();
        for(var att : ctx.attribute()){
            attributes.add((Attribute) visit(att));
        }
        return new SelfClosingTag(ctx.ID().getText(),attributes);
    }

    @Override
    public HtmlText visitNormalHtmlText(AngularParser.NormalHtmlTextContext ctx) {
        return new HtmlText(ctx.getText());
    }

    @Override
    public Node visitHtmlInterpolation(AngularParser.HtmlInterpolationContext ctx) {
        return visitInterpolation(ctx.interpolation());
    }

    @Override
    public Interpolation visitInterpolation(AngularParser.InterpolationContext ctx) {
        List<Value> values = new ArrayList<>();

        for (var val : ctx.value()){
            values.add(visitValue(val));
        }

        return new Interpolation(values);
    }



    // Atts
    @Override
    public NgIfStatement visitNgIf(AngularParser.NgIfContext ctx) {
        return visitNgIfStatement(ctx.ngIfStatement());
    }

    @Override
    public NgIfStatement visitNgIfStatement(AngularParser.NgIfStatementContext ctx) {
        return new NgIfStatement((Value)visit(ctx.value()));
    }

    @Override
    public OpenParenAttribute visitOpenParenAttribute(AngularParser.OpenParenAttributeContext ctx) {
        return new OpenParenAttribute(ctx.ID().getText(),(Value)visit(ctx.value()));
    }

    @Override
    public OpenBracketAttribute visitOpenBracketAttribute(AngularParser.OpenBracketAttributeContext ctx) {
        return new OpenBracketAttribute(ctx.ID().getText(),(Value)visit(ctx.value()));
    }

    @Override
    public NgForStatement visitNgFor(AngularParser.NgForContext ctx) {
        return visitNgForStatement(ctx.ngForStatement());
    }

    @Override
    public NgForStatement visitNgForStatement(AngularParser.NgForStatementContext ctx) {
        return new NgForStatement(ctx.ID(0).getText(),ctx.ID(1).getText());
    }

    @Override
    public DoubleQuotedAttribute visitDoubleQuotedAttribute(AngularParser.DoubleQuotedAttributeContext ctx) {
        return new DoubleQuotedAttribute(ctx.getText());
    }

    // End Atts
    @Override
    public ClassNode visitClass(AngularParser.ClassContext ctx) {
        String id = ctx.classStructure().ID().toString();
        var statements = ctx.classStructure().genericStatement();

        final List<Generic> genericList = new ArrayList<>();
        for (var g : statements) {
            genericList.add(visitGenericStatement(g));
        }

        return new ClassNode(id, genericList);
    }


    public Generic visitGenericStatement(AngularParser.GenericStatementContext ctx) {
        //AngularParser.VariableDeclarationContext.class
        var x = ctx.getChild(0);
        if (x.getClass() == AngularParser.VariableDeclarationContext.class) {
            return visitVariableDeclaration((AngularParser.VariableDeclarationContext) x);
        }
        if (x.getClass() == AngularParser.FunctionContext.class) {
            return visitFunction((AngularParser.FunctionContext) x);
        }
        if (x.getClass() == AngularParser.AssignStatementContext.class) {
            return visitAssign((AngularParser.AssignContext) ((AngularParser.AssignStatementContext) x).parent);
        }
        if (x.getClass() == AngularParser.ReturnStatementContext.class) {
            return visitReturnStatement((AngularParser.ReturnStatementContext) x);
        }
        if (x.getClass() == AngularParser.ArrayDeclarationContext.class) {
            return visitArrayDeclaration((AngularParser.ArrayDeclarationContext) x);
        }

        if (ctx.getClass() == AngularParser.IfContext.class) {
            return visitIf((AngularParser.IfContext) ctx);
        }
        if (ctx.getClass() == AngularParser.ValueTypeContext.class) {
            return visitValueType((AngularParser.ValueTypeContext) ctx);
        }
        if (ctx.getClass() == AngularParser.ForContext.class) {
            return visitFor((AngularParser.ForContext) ctx);
        }
        // TODO Generic
        System.out.println(ctx.getClass());

        return null;
    }

    @Override
    public Generic visitGeneric(AngularParser.GenericContext ctx) {
        return visitGenericStatement(ctx.genericStatement());
    }


    @Override
    public Import visitImportStatement(AngularParser.ImportStatementContext ctx) {
        Import imprt = new Import();

        if (ctx.Component() != null) {
            imprt.setType(ImportType.Component);
        } else if (ctx.ID() != null) {
            imprt.setType(ImportType.ID);
            imprt.setId(ctx.ID().getText());
        } else if (ctx.NgFor() != null) {
            imprt.setType(ImportType.NgFor);
        } else if (ctx.NgIf() != null) {
            imprt.setType(ImportType.NgIf);
        }

        imprt.setFrom(ctx.SingleQuote().getText());

        return imprt;
    }

    @Override
    public Interface visitInterface(AngularParser.InterfaceContext ctx) {
        return visitInterfaceDecl((AngularParser.InterfaceDeclContext) ctx.Interface());
    }

    @Override
    public VariableName visitVariableNaming(AngularParser.VariableNamingContext ctx) {
        VariableName variableName = new VariableName();

        variableName.setId(ctx.ID().getText());
        if (ctx.Const() != null) {
            variableName.setStoreType(VarStoreType.Const);
        }
        if (ctx.Let() != null) {
            variableName.setStoreType(VarStoreType.Let);
        }
        if (ctx.Var() != null) {
            variableName.setStoreType(VarStoreType.Var);
        }
        if (ctx.varType() != null)
            variableName.setDataType(ctx.varType().getText());

        return variableName;
    }




    @Override
    public Value visitEventValue(AngularParser.EventValueContext ctx) {
        return visitValue(ctx.value());
    }


    @Override
    public VariableValue visitVariableValue(AngularParser.VariableValueContext ctx) {
        return new VariableValue(ctx.getText());
    }

    @Override
    public ValueDotValue visitValueDotValue(AngularParser.ValueDotValueContext ctx) {
        var v = visitValue(ctx.value(0));
        var dv = visitValue(ctx.value(1));
        return new ValueDotValue(v, dv);
    }



    @Override
    public NullableValue visitNullableValue(AngularParser.NullableValueContext ctx) {
        return new NullableValue(visitValue(ctx.value()));
    }

    @Override
    public NullableDotValue visitNullableDotValue(AngularParser.NullableDotValueContext ctx) {
        var v = visitValue(ctx.value(0));
        var dv = visitValue(ctx.value(1));
        return new NullableDotValue(v, dv);
    }

    @Override
    public FunctionDeclaration visitFunction(AngularParser.FunctionContext ctx) {
        return visitFunctionDeclaration(ctx.functionDeclaration());
    }



    @Override
    public ValueOrValue visitValueOrValue(AngularParser.ValueOrValueContext ctx) {
        var v = visitValue(ctx.value(0));
        var dv = visitValue(ctx.value(1));
        return new ValueOrValue(v, dv);
    }





    @Override
    public StringValue visitStringValue(AngularParser.StringValueContext ctx) {
        return new StringValue(unquote(ctx.getText()));
    }







    @Override
    public Value visitValueType(AngularParser.ValueTypeContext ctx) {
        return visitValue(ctx.value());
    }




    @Override
    public Assign visitAssign(AngularParser.AssignContext ctx) {
        return visitAssignStatement(ctx.assignStatement());
    }

    @Override
    public ThisorId visitThisorId(AngularParser.ThisorIdContext ctx) {
        if (ctx == null) return null;
        return new ThisorId(ctx.ID() != null ? ctx.ID().getText() : "");
    }



    @Override
    public If visitIf(AngularParser.IfContext ctx) {
        return visitIfStatement(ctx.ifStatement());
    }

    @Override
    public ForLoop visitFor(AngularParser.ForContext ctx) {
        return visitForLoop(ctx.forLoop());
    }



    Value visitValue(AngularParser.ValueContext ctx) {

        if (ctx.getClass() == AngularParser.ThisDotValueContext.class) {
            return visitThisDotValue((AngularParser.ThisDotValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.EventValueContext.class) {
            return visitEventValue((AngularParser.EventValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.ValueDotValueContext.class) {
            return visitValueDotValue((AngularParser.ValueDotValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.VariableValueContext.class) {
            return visitVariableValue((AngularParser.VariableValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.NullableDotValueContext.class) {
            return visitNullableDotValue((AngularParser.NullableDotValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.ValueOrValueContext.class) {
            return visitValueOrValue((AngularParser.ValueOrValueContext) ctx);
        }
        if (ctx.getClass() == AngularParser.ConditionalStatementContext.class) {
            return visitConditionalStatement((AngularParser.ConditionalStatementContext) ctx);
        }

        // TODO Value
//        System.out.println(ctx.getText());
//        System.out.println(ctx.getClass());


        var child = ctx.getChild(0);
        if (child.getClass() == AngularParser.ArrayInfoContext.class) {
            return visitArrayInfo((AngularParser.ArrayInfoContext) child);
        }
        if (child.getClass() == AngularParser.JsonObjectContext.class) {
            return visitJsonObject((AngularParser.JsonObjectContext) child);
        }
        if (child.getClass() == AngularParser.StringContext.class) {
            return visitStringValue((AngularParser.StringValueContext) ((AngularParser.StringContext) child).parent);
        }
        if (child.getClass() == TerminalNodeImpl.class) {
            return new PrimitiveValue(child.getText());
        }
        if (child.getClass() == AngularParser.FunctionCallContext.class) {
            return visitFunctionCall((AngularParser.FunctionCallContext) child);
        }
        if (child.getClass() == AngularParser.FunctionBodyContext.class) {
            return visitFunctionBody((AngularParser.FunctionBodyContext) child);
        }


        try{
            return (Value) visit(ctx);
        }
        catch (Exception e){
            return null;
        }
    }

    @Override
    public VariableDeclaration visitVariableDeclaration(AngularParser.VariableDeclarationContext ctx) {
        var naming = visitVariableNaming(ctx.variableNaming());
        var value = visitValue(ctx.value());
        return new VariableDeclaration(value, naming);
    }

    @Override
    public ArrayDeclaration visitArrayDeclaration(AngularParser.ArrayDeclarationContext ctx) {
        var naming = visitVariableNaming(ctx.variableNaming());
        var value = visitArrayInfo(ctx.arrayInfo());
        return new ArrayDeclaration(naming, value);
    }

    @Override
    public ArrayInfo visitArrayInfo(AngularParser.ArrayInfoContext ctx) {
        List<Value> valueList = new ArrayList<>();
        for (var x : ctx.value()) {
            valueList.add(visitValue(x));
        }
        return new ArrayInfo(valueList);
    }

    @Override
    public FunctionDeclaration visitFunctionDeclaration(AngularParser.FunctionDeclarationContext ctx) {
        var id = ctx.ID().getText();
        var body = visitFunctionBody(ctx.functionBody());
        return new FunctionDeclaration(id, body);
    }

    @Override
    public FunctionBody visitFunctionBody(AngularParser.FunctionBodyContext ctx) {
        List<VariableName> variableNameList = new ArrayList<>();
        for (var naming : ctx.variableNaming()) {
            variableNameList.add(visitVariableNaming(naming));
        }
        List<Generic> genericList = new ArrayList<>();
        for (var generic : ctx.genericStatement()) {
            genericList.add(visitGenericStatement(generic));
        }

        return new FunctionBody(variableNameList, genericList);
    }

    @Override
    public FunctionCall visitFunctionCall(AngularParser.FunctionCallContext ctx) {
        var id = ctx.ID().getText();
        List<Value> valueList = new ArrayList<>();
        for (var value : ctx.value()) {
            valueList.add(visitValue(value));
        }
        return new FunctionCall(id, valueList);
    }

    @Override
    public Assign visitAssignStatement(AngularParser.AssignStatementContext ctx) {
        var thisOrId = visitThisorId(ctx.thisorId());
        var value = visitValue(ctx.value());
        var id = ctx.ID().getText();
        return new Assign(thisOrId, value, id);
    }


    @Override
    public Return visitReturnStatement(AngularParser.ReturnStatementContext ctx) {
        var thisOrId = visitThisorId(ctx.thisorId());
        var value = visitValue(ctx.value());
        return new Return(thisOrId, value);
    }

    @Override
    public If visitIfStatement(AngularParser.IfStatementContext ctx) {
        var value = visitValue(ctx.value());
        List<Generic> genericList = new ArrayList<>();
        for (var g : ctx.genericStatement()) {
            genericList.add(visitGenericStatement(g));
        }
        If if_ = new If(value, genericList);
        if (ctx.elseIf() != null) {
            if_.setElseIf(visitElseIf(ctx.elseIf()));
        }
        if (ctx.else_() != null) {
            if_.setElse_(visitElse(ctx.else_()));
        }
        return if_;
    }

    @Override
    public ElseIf visitElseIf(AngularParser.ElseIfContext ctx) {
        var value = visitValue(ctx.ifStatement().value());
        List<Generic> genericList = new ArrayList<>();
        for (var g : ctx.ifStatement().genericStatement()) {
            genericList.add(visitGenericStatement(g));
        }
        ElseIf elseIf = new ElseIf(value, genericList);

        if (ctx.ifStatement().elseIf() != null) {
            elseIf.setElseIf(visitElseIf(ctx.ifStatement().elseIf()));
        }
        if (ctx.ifStatement().else_() != null) {
            elseIf.setElse_(visitElse(ctx.ifStatement().else_()));
        }

        return elseIf;
    }

    @Override
    public Else visitElse(AngularParser.ElseContext ctx) {
        List<Generic> genericList = new ArrayList<>();
        for (var g : ctx.genericStatement()) {
            genericList.add(visitGenericStatement(g));
        }
        return new Else(genericList);
    }

    @Override
    public ConditionalState visitConditionalStatement(AngularParser.ConditionalStatementContext ctx) {
        var op = visitLogicalOp(ctx.logicalOp());
        var v1 = visitValue(ctx.value(0));
        var v2 = visitValue(ctx.value(1));
        return new ConditionalState(v1, v2, op);
    }

    @Override
    public LogicalOp visitLogicalOp(AngularParser.LogicalOpContext ctx) {
        return new LogicalOp(ctx.getText());
    }


    @Override
    public ForLoop visitForLoop(AngularParser.ForLoopContext ctx) {
        var let = ctx.ID(0).getText();
        var of = ctx.ID(1).getText();
        if (ctx.forBody().getClass() == AngularParser.SingleLineForLoopContext.class) {
            return new ForLoop(let, of, visitSingleLineForLoop((AngularParser.SingleLineForLoopContext) ctx.forBody()));
        } else {
            return new ForLoop(let, of, visitMultipleLinesForLoop((AngularParser.MultipleLinesForLoopContext) ctx.forBody()));
        }
    }


    @Override
    public ForBody visitSingleLineForLoop(AngularParser.SingleLineForLoopContext ctx) {
        List<Generic> genericList = new ArrayList<>();
        genericList.add(visitGenericStatement(ctx.genericStatement()));
        return new ForBody(genericList);
    }

    @Override
    public ForBody visitMultipleLinesForLoop(AngularParser.MultipleLinesForLoopContext ctx) {
        List<Generic> genericList = new ArrayList<>();
        for (var g : ctx.genericStatement())
            genericList.add(visitGenericStatement(g));
        return new ForBody(genericList);
    }

    @Override
    public JsonObject visitJsonObject(AngularParser.JsonObjectContext ctx) {
        if (ctx.ID().size() != ctx.value().size())
            return null;
        Map<String, Value> jsonMap = new HashMap<>();
        for (int i = 0; i < ctx.ID().size(); i++) {
            jsonMap.put(ctx.ID(i).getText(), visitValue(ctx.value(i)));
        }
        return new JsonObject(jsonMap);
    }


    // Utility method to remove quotes from a string
    private String unquote(String text) {
        if (text.startsWith("'") || text.startsWith("`")) {
            return text.substring(1, text.length() - 1);
        }
        return text;
    }
}
