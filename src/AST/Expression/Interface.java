package AST.Expression;

import AST.Node;
import AST.Variables.VariableName;
import AST.WithChildrenNode;
import AST.DeclerationNode;

import java.util.ArrayList;
import java.util.List;

public class Interface extends Expression implements DeclerationNode, WithChildrenNode {

    String id;
    List<VariableName> variableNameList;

    public Interface() {
    }

    public Interface(String id, List<VariableName> variableNameList) {
        this.id = id;
        this.variableNameList = variableNameList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VariableName> getVariableNameList() {
        return variableNameList;
    }

    public void setVariableNameList(List<VariableName> variableNameList) {
        this.variableNameList = variableNameList;
    }

    @Override
    public String getName() {
        return id;
    }

    @Override
    public List<Node> getChildren() {
        List<Node> list =new ArrayList();
        list.addAll(variableNameList);
        return list;
    }


    @Override
    public String toString() {
        return "Interface{" +
                "id='" + id + '\'' +
                ", variableNameList=" + variableNameList +
                '}';
    }
}
