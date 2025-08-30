package AST.Value.HtmlTags;

import AST.Node;
import AST.Value.HtmlTags.attribute.Attribute;

import java.util.List;

public class SelfClosingTag extends HtmlTags{
    String ID;
    List<Attribute> attributeList;

    public SelfClosingTag(String ID, List<Attribute> attributeList) {
        this.ID = ID;
        this.attributeList = attributeList;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public List<Attribute> getAttributeList() {
        return attributeList;
    }

    public void setAttributeList(List<Attribute> attributeList) {
        this.attributeList = attributeList;
    }

    @Override
    public String toString() {
        return "<"  + ID + " " + attributeList + "/>\n";
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("result += \"<").append(ID).append(" ");
        for(var att:attributeList){
            builder.append(att.getBuildCode()).append(' ');
        }
        builder.append("/>\"");

        return builder.toString();
    }

    @Override
    public List<Node> getChildren() {
        return List.of();
    }
}
