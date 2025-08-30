package AST.Value.HtmlTags;

import AST.Node;

import java.util.List;

public class PairedTag extends HtmlTags{

    OpenTag openTag;
    CloseTag closeTag;
    List<HtmlTags> tagsList;

    public OpenTag getOpenTag() {
        return openTag;
    }

    public void setOpenTag(OpenTag openTag) {
        this.openTag = openTag;
    }

    public CloseTag getCloseTag() {
        return closeTag;
    }

    public void setCloseTag(CloseTag closeTag) {
        this.closeTag = closeTag;
    }

    public List<HtmlTags> getTagsList() {
        return tagsList;
    }

    public void setTagsList(List<HtmlTags> tagsList) {
        this.tagsList = tagsList;
    }

    public PairedTag(OpenTag openTag, CloseTag closeTag, List<HtmlTags> tagsList) {
        this.openTag = openTag;
        this.closeTag = closeTag;
        this.tagsList = tagsList;
    }

    @Override
    public String toString() {
        return  "\n"+ openTag + "\n" + tagsList + "\n" + closeTag + "\n\n";
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append(openTag.getBuildCode()).append('\n');
        for(var tag:tagsList){
            builder.append(tag.getBuildCode()).append('\n');
        }
        builder.append(closeTag.getBuildCode()).append('\n');

        var result = builder.toString();;

        var ngIf = openTag.getNgIf();
        var ngFor = openTag.getNgFor();

        if(ngIf != null){
            result = ngIf.getBuildCode().replace("HTML",result );
        }
        if(ngFor != null){
            result = ngFor.getBuildCode().replace("HTML",result);
        }

        return result;
    }

    @Override
    public List<Node> getChildren() {
        List<Node> l = new java.util.ArrayList<>(tagsList);
        l.add(openTag);
        l.add(closeTag);
        return l;
    }
}
