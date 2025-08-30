package AST.Expression;

import AST.Node;
import AST.Value.Generic.ThisorId;
import AST.Value.Value;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class Return extends Generic implements WithChildrenNode {
    ThisorId thisorId;
    Value value;

    public Return(ThisorId thisorId, Value value) {
        this.thisorId = thisorId;
        this.value = value;
    }

    public ThisorId getThisorId() {
        return thisorId;
    }

    public void setThisorId(ThisorId thisorId) {
        this.thisorId = thisorId;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "return "+ (thisorId == null ? "": thisorId +".") + value;
    }

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(value);
        return l;
    }

    @Override
    public String getCode() {
        return "return " + value.getCode() + " ;";
    }
}
