package AST.Value;

import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class ValueOrValue extends Value implements WithChildrenNode {
    Value value;
    Value orValue;

    public ValueOrValue(Value value, Value orValue) {
        this.value = value;
        this.orValue = orValue;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public Value getOrValue() {
        return orValue;
    }

    public void setOrValue(Value orValue) {
        this.orValue = orValue;
    }

    @Override
    public String toString() {
        return value + " || " + orValue;
    }

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(value);
        l.add(orValue);
        return l;
    }

    @Override
    public String getCode() {
        return value.getCode() + " || "+ orValue.getCode();
    }
}
