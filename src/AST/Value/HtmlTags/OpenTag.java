package AST.Value.HtmlTags;


import AST.Node;
import AST.Value.HtmlTags.attribute.Attribute;
import AST.Value.HtmlTags.attribute.NgForStatement;
import AST.Value.HtmlTags.attribute.NgIfStatement;

import java.util.List;

public class OpenTag extends HtmlTags{
    List<Attribute> attributeList;
    String tagName;

    public OpenTag(String tagName,List<Attribute> attributeList) {
        this.attributeList = attributeList;
        this.tagName = tagName;
    }

    public List<Attribute> getAttributeList() {
        return attributeList;
    }

    public void setAttributeList(List<Attribute> attributeList) {
        this.attributeList = attributeList;
    }

    @Override
    public String toString() {
        return "<"  + tagName + " " + attributeList + ">\n";
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("result += \"<").append(tagName).append(' ');


        for(var att:attributeList){
            if(att instanceof  NgIfStatement){

                continue;
            }
            if(att instanceof  NgForStatement){

                continue;
            }
            builder.append(att.getBuildCode()).append(' ');
        }
        builder.append('>').append("\";\n");


        return builder.toString();
    }

    NgForStatement getNgFor(){
        for(var att:attributeList){

            if(att instanceof  NgForStatement){
                return  (NgForStatement) att;
            }
        }
        return null;
    }

    NgIfStatement getNgIf(){
        for(var att:attributeList){
            if(att instanceof  NgIfStatement){
                return  (NgIfStatement) att;
            }
        }
        return null;
    }

    @Override
    public List<Node> getChildren() {
//        System.out.println(attributeList);
        return List.copyOf(attributeList);
    }
}
