package AST.Value.Generic;

import AST.DeclerationNode;
import AST.Expression.Generic;
import AST.NamedNode;
import AST.Node;
import AST.Value.Value;
import AST.Variables.VariableName;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class VariableDeclaration extends Generic implements WithChildrenNode , DeclerationNode {
    VariableName variableName;
    Value value;


    @Override
    public List<Node> getChildren() {
        List l = new ArrayList<>();
        l.add(value);
        return l;
    }

    @Override
    public String getName() {
        return variableName.getName();
    }

    public VariableDeclaration(Value value, VariableName variableName) {
        this.value = value;
        this.variableName = variableName;
    }

    public VariableName getVariableName() {
        return variableName;
    }

    public void setVariableName(VariableName variableName) {
        this.variableName = variableName;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Variable : " + variableName + "\n value : " + value + "\n";
    }

    @Override
    public String getCode() {
        return variableName.getCode() +(value != null ? " = "+ value.getCode() + " ;" : ";");
    }
}
