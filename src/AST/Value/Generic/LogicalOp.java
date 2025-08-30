package AST.Value.Generic;

import AST.Node;
import AST.Value.Generic.Enums.LogicalOpType;

public class LogicalOp extends Node {
    String logicalOpType;

    public LogicalOp(String logicalOpType) {
        this.logicalOpType = logicalOpType;
    }

    public String  getLogicalOpType() {
        return logicalOpType;
    }

    public void setLogicalOpType(String logicalOpType) {
        this.logicalOpType = logicalOpType;
    }

    @Override
    public String toString() {
        return logicalOpType;
    }
}
