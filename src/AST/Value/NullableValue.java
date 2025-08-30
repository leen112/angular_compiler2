package AST.Value;

import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class NullableValue extends Value implements WithChildrenNode {
    Value value;

    public NullableValue(Value value) {
        this.value = value;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value + "?";
    }

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(value);
        return l;
    }

    @Override
    public String getCode() {
        return value.getCode();
    }
}
