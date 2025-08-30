package AST.Value.Generic;

import AST.Node;
import AST.Value.Value;

import java.util.List;

public class LogicalStatement extends Node {
    List<Value> valueList;
    List<LogicalOp> logicalOpList;

    public LogicalStatement(List<Value> valueList, List<LogicalOp> logicalOpList) {
        this.valueList = valueList;
        this.logicalOpList = logicalOpList;
    }

    public List<Value> getValueList() {
        return valueList;
    }

    public void setValueList(List<Value> valueList) {
        this.valueList = valueList;
    }

    public List<LogicalOp> getLogicalOpList() {
        return logicalOpList;
    }

    public void setLogicalOpList(List<LogicalOp> logicalOpList) {
        this.logicalOpList = logicalOpList;
    }
}
