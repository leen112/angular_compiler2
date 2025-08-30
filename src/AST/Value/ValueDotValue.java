package AST.Value;

import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class ValueDotValue extends Value implements WithChildrenNode {
    Value value;
    Value dotValue;

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(value);
        return l;
    }

    public ValueDotValue(Value value, Value dotValue) {
        this.value = value;
        this.dotValue = dotValue;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public Value getDotValue() {
        return dotValue;
    }

    public void setDotValue(Value dotValue) {
        this.dotValue = dotValue;
    }

    @Override
    public String toString() {
        return value + "." + dotValue;
    }

    @Override
    public String getCode() {
        return value.getCode() + "." + dotValue.getCode();
    }
}
