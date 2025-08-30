package AST.Value.Generic;

import AST.Expression.Generic;
import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class Else extends Node implements WithChildrenNode {
    List<Generic> genericList;


    @Override
    public List<Node> getChildren() {
        return new ArrayList<>(genericList);
    }

    public Else(List<Generic> genericList) {
        this.genericList = genericList;
    }

    public List<Generic> getGenericList() {
        return genericList;
    }

    public void setGenericList(List<Generic> genericList) {
        this.genericList = genericList;
    }

    public String getCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("else {\n");

        for(var gen:genericList){
            builder.append(gen.getCode()).append(";\n");

        }
        builder.append("}\n");

        return builder.toString();
    }
}
