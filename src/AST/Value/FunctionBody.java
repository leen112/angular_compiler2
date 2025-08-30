package AST.Value;

import AST.FunctionDeclerationNode;
import AST.Node;
import AST.Expression.Generic;
import AST.Variables.VariableName;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class FunctionBody extends Value implements WithChildrenNode  {
    List<VariableName> variableNameList;
    List<Generic> genericList;

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.addAll(genericList);
        l.addAll(variableNameList);
        return l;
    }

    public FunctionBody(List<VariableName> variableNameList, List<Generic> genericList) {
        this.variableNameList = variableNameList;
        this.genericList = genericList;
    }

    public List<VariableName> getVariableNameList() {
        return variableNameList;
    }

    public void setVariableNameList(List<VariableName> variableNameList) {
        this.variableNameList = variableNameList;
    }

    public List<Generic> getGenericStatementList() {
        return genericList;
    }

    public void setGenericStatementList(List<Generic> genericList) {
        this.genericList = genericList;
    }

    @Override
    public String toString() {
        return "FunctionBody{" +
                "variableNameList=" + variableNameList +
                ", genericList=" + genericList +
                '}';
    }

    @Override
    public String getCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("(");

        for(var variable : variableNameList){
            builder.append(variable.getCode()).append(",");
        }
        builder.append(")\n{\n");

        for(var gen : genericList){
            builder.append(gen.getCode()).append(";\n");
        }
        builder.append("build();\n");
        builder.append("}\n");
        return builder.toString();
    }
}
