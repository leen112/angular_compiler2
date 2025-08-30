package AST.Component;

import AST.Node;
import AST.Value.HtmlTags.HtmlTags;
import AST.WithChildrenNode;

import java.util.List;

public class TemplateHtml extends ComponentInfo implements WithChildrenNode {
    List<HtmlTags> tagsList;

    public TemplateHtml(List<HtmlTags> tagsList) {
        this.tagsList = tagsList;
    }

    public List<HtmlTags> getTagsList() {
        return tagsList;
    }

    public void setTagsList(List<HtmlTags> tagsList) {
        this.tagsList = tagsList;
    }

    @Override
    public String toString() {
        return "TemplateHtml " + tagsList + "\n";
    }

    @Override
    public String toCode() {
        StringBuilder builder = new StringBuilder();

        for (var html : tagsList){
            builder.append(html.getBuildCode()).append('\n');
        }

        return builder.toString();
    }

    @Override
    public List<Node> getChildren() {

        return List.copyOf(tagsList);
    }
}
