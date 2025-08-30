package AST.Value;

import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class ArrayInfo extends Value implements WithChildrenNode {
    List<Value> valueList;

    public ArrayInfo(List<Value> valueList) {
        this.valueList = valueList;
    }

    public List<Value> getValueList() {
        return valueList;
    }

    public void setValueList(List<Value> valueList) {
        this.valueList = valueList;
    }

    @Override
    public String toString() {
        return valueList.toString();
    }

    @Override
    public List<Node> getChildren() {
        return new ArrayList<>(valueList);
    }

    @Override
    public String getCode() {
        StringBuilder builder = new StringBuilder();
        builder.append('[');
        for(var value:valueList){
            builder.append(value.getCode()).append(",");
        }
        builder.append(']');
        return builder.toString();
    }
}
