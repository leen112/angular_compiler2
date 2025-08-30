package AST.Value.Generic;

import AST.Expression.Generic;
import AST.Node;
import AST.Value.Value;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Assign extends Generic implements WithChildrenNode {
    ThisorId thisorId;
    Value value;
    String ID;

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList<>();
        l.add(value);
        return l;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public Assign(ThisorId thisorId, Value value, String ID) {
        this.thisorId = thisorId;
        this.value = value;
        this.ID = ID;
    }

    @Override
    public String toString() {
        return (thisorId != null ? thisorId + "." : "") + ID + " = " + value + "\n";
    }

    String getIdDot(){
        return (thisorId != null && !Objects.equals(thisorId.toString(), "") ? thisorId + "." : "");
    }

    @Override
    public String getCode() {
        return getIdDot() + ID + " = " + value.getCode();
    }
}
