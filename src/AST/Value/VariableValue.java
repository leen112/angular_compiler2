package AST.Value;

import AST.NamedNode;

public class VariableValue extends Value implements NamedNode {
    String variableName;

    public VariableValue(String variableName) {
        this.variableName = variableName;
    }

    public String getName() {
        return variableName;
    }

    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    @Override
    public String toString() {
        return "Variable " + variableName;
    }

    @Override
    public String getCode() {
        return variableName;
    }
}
