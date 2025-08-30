package AST.Expression;

import AST.Node;
import AST.WithChildrenNode;
import AST.DeclerationNode;

import java.util.ArrayList;
import java.util.List;

public class ClassNode extends Expression implements DeclerationNode, WithChildrenNode {
    String ID;
    List<Generic> genericList;

    public ClassNode(String ID, List<Generic> genericList) {
        this.ID = ID;
        this.genericList = genericList;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public List<Generic> getGenericStatementList() {
        return genericList;
    }

    public void setGenericStatementList(List<Generic> genericList) {
        this.genericList = genericList;
    }

    @Override
    public String getName() {
        return ID;
    }

    @Override
    public List<Node> getChildren() {
        List<Node> list =new ArrayList();
        list.addAll(genericList);
        return list;
    }

    @Override
    public String toString() {
        return "Class{" +
                "ID='" + ID + '\'' +
                ", genericList=" + genericList +
                '}';
    }

    public String getScript(){
        StringBuilder builder = new StringBuilder();
        for(var gen:genericList){
            builder.append(gen.getCode()).append("\n");
        }
        return builder.toString();
    }
}
