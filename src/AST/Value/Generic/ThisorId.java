package AST.Value.Generic;

import AST.Node;
import AST.Value.Generic.Enums.ThisorIdType;

public class ThisorId extends Node {
    String thisOrId;

    public String getThisOrId() {
        return thisOrId;
    }

    public void setThisOrId(String thisOrId) {
        this.thisOrId = thisOrId;
    }

    public ThisorId(String thisOrId) {
        this.thisOrId = thisOrId;
    }

    @Override
    public String toString() {
        return thisOrId;
    }
}
