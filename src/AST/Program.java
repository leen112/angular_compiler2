package AST;

import AST.Expression.ClassNode;
import AST.Expression.Component;
import AST.Expression.Expression;
import util.FileUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Program extends Node implements WithChildrenNode{
    List<Expression> expressions;

    public List<Expression> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<Expression> expressions) {
        this.expressions = expressions;
    }

    public Program(List<Expression> expressions) {
        this.expressions = expressions;
    }


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Progam : \n");

        for(Expression e:expressions)
            builder.append("\t").append(e).append("\n");

        return builder.toString();
    }

    @Override
    public List<Node> getChildren() {
        List<Node> list =new ArrayList();
        list.addAll(expressions);
        return list;
    }

    public String codeGeneration() {
        String result = "";
        try {
            result = FileUtil.read("./src/templates/html.temp");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ClassNode classNode = null;
        Component component = null;
        for(var exp:expressions){
            if(exp instanceof ClassNode){
                classNode = (ClassNode) exp;
            }
            if(exp instanceof Component){
                component = (Component) exp;
            }
        }

        String temp = "";
        String style = "";
        if(classNode != null){
            temp += classNode.getScript() + "\n";
        }
        if(component != null){
            temp += component.getBuildCode() + "\n";
            style = component.getStyle();
        }
        result = result.replace("GENERATED_SCRIPT",temp);
        result = result.replace("GENERATED_STYLE",style);


        try {
            FileUtil.write("./src/outputs/example.html",result);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
