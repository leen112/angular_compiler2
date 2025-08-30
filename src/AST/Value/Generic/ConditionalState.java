package AST.Value.Generic;

import AST.Node;
import AST.Value.Value;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class ConditionalState extends Value implements WithChildrenNode {
    Value v1, v2;
    LogicalOp logicalOpList;


    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(v1);
        l.add(v2);
        return l;
    }

    public ConditionalState(Value v1, Value v2, LogicalOp logicalOpList) {
        this.v1 = v1;
        this.v2 = v2;
        this.logicalOpList = logicalOpList;
    }

    public Value getV1() {
        return v1;
    }

    public void setV1(Value v1) {
        this.v1 = v1;
    }

    public Value getV2() {
        return v2;
    }

    public void setV2(Value v2) {
        this.v2 = v2;
    }

    public LogicalOp getLogicalOpList() {
        return logicalOpList;
    }

    public void setLogicalOpList(LogicalOp logicalOpList) {
        this.logicalOpList = logicalOpList;
    }

    @Override
    public String toString() {
        return v1 + " " + logicalOpList + " " + v2;
    }

    @Override
    public String getCode() {
        return v1.getCode() + " " + logicalOpList + " " + v2.getCode();
    }
}
