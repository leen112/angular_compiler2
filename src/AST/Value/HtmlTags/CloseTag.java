package AST.Value.HtmlTags;

import AST.Node;

import java.util.List;

public class CloseTag extends HtmlTags{
    String ID;

    public CloseTag(String ID) {
        this.ID = ID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "</" + getID() + ">";
    }

    @Override
    public String getBuildCode() {
        return "result += \"" + toString() + "\";";
    }

    @Override
    public List<Node> getChildren() {
        return List.of();
    }
}
