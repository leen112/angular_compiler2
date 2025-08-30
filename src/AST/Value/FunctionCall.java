package AST.Value;

import AST.FunctionCallNode;
import AST.NamedNode;

import java.util.List;
import java.util.Objects;

public class FunctionCall extends Value implements NamedNode, FunctionCallNode {
    String ID;
    List<Value> valueList;


    @Override
    public int getPrams() {
        return valueList.size();
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public List<Value> getValueList() {
        return valueList;
    }

    public void setValueList(List<Value> valueList) {
        this.valueList = valueList;
    }

    public FunctionCall(String ID, List<Value> valueList) {
        this.ID = ID;
        this.valueList = valueList;
    }

    @Override
    public String toString() {
        return (ID + valueList).replace("[", "(").replace("]", ")");
    }

    @Override
    public String getName() {
        return ID;
    }

    @Override
    public String getCode() {
        StringBuilder builder = new StringBuilder();

        builder.append(ID).append(" (");
        if (Objects.equals(ID, "parse")) {
            Value v = valueList.getFirst();
            builder.append("document.getElementById(\"").append(v.getCode()).append("\").value");
        } else {
            for (var value : valueList) {
                builder.append(value.getCode()).append(",");
            }
        }
        builder.append(")");
        return builder.toString();
    }
}
