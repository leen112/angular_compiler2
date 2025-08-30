package AST.Value.HtmlTags.attribute;

import AST.NamedNode;

public class NgForStatement extends Attribute  {
    String ID1,ID2;

    public String getID1() {
        return ID1;
    }

    public void setID1(String ID1) {
        this.ID1 = ID1;
    }

    public String getID2() {
        return ID2;
    }

    public void setID2(String ID2) {
        this.ID2 = ID2;
    }

    public NgForStatement(String ID1, String ID2) {
        this.ID1 = ID1;
        this.ID2 = ID2;
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("for(let ").append(ID1).append(" of ").append(ID2).append("){\nHTML\n}\n");


        return builder.toString();

    }

}
