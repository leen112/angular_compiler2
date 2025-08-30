package AST.Value.Generic;

import AST.Expression.Generic;
import AST.Node;
import AST.Value.Value;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class If extends Generic implements WithChildrenNode {
    Value condition;
    List<Generic> genericList;
    ElseIf elseIf;
    Else else_;

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList<>(genericList);
        l.add(condition);
        if (elseIf != null)
            l.add(elseIf);
        if (else_ != null)
            l.add(else_);
        return l;
    }

    public Else getElse_() {
        return else_;
    }

    public void setElse_(Else else_) {
        this.else_ = else_;
    }

    public If(Value condition, List<Generic> genericList) {
        this.condition = condition;
        this.genericList = genericList;
    }

    public Value getCondition() {
        return condition;
    }

    public void setCondition(Value condition) {
        this.condition = condition;
    }

    public List<Generic> getGenericList() {
        return genericList;
    }

    public void setGenericList(List<Generic> genericList) {
        this.genericList = genericList;
    }

    public ElseIf getElseIf() {
        return elseIf;
    }

    public void setElseIf(ElseIf elseIf) {
        this.elseIf = elseIf;
    }

    @Override
    public String toString() {
        return "if (" + condition + ")\n" + genericList + "\nelse if : " + elseIf + "\nelse : " + else_;
    }


    @Override
    public String getCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("if(").append(condition.getCode()).append("){");

        for(var gen:genericList){
            builder.append(gen.getCode()).append(";\n");

        }
        builder.append('}');

        if(elseIf != null)
            builder.append(elseIf.getCode());

        if(else_ != null)
            builder.append(else_.getCode());

        return builder.toString();
    }
}
