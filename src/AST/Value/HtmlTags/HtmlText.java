package AST.Value.HtmlTags;

import AST.Node;

import java.util.List;

public class HtmlText extends HtmlTags{
    String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public HtmlText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text + '\n';
    }

    @Override
    public String getBuildCode() {
        return "result += '" + toString().trim() + "';";
    }

    @Override
    public List<Node> getChildren() {
        return List.of();
    }
}
