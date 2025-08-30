package AST.Value.Generic;

import AST.Expression.Generic;
import AST.Node;

import java.util.List;

public class ForBody extends Node {
    List<Generic> genericList;

    public ForBody(List<Generic> genericList) {
        this.genericList = genericList;
    }

    public List<Generic> getGenericStatementList() {
        return genericList;
    }

    public void setGenericStatementList(List<Generic> genericList) {
        this.genericList = genericList;
    }

    @Override
    public String toString() {
        return genericList + "";
    }

    public String getCode(){
        StringBuilder builder = new StringBuilder();
        builder.append("{\n");
        for(var gen:genericList){
            builder.append(gen.getCode()).append(";\n");
        }
        builder.append("}");
        return builder.toString();
    }
}
