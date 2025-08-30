package AST.Value.HtmlTags.attribute;

public class DoubleQuotedAttribute extends Attribute{

    String attribute;

    public String getAttribute() {
        return attribute;
    }

    public void setAttribute(String attribute) {
        this.attribute = attribute;
    }

    public DoubleQuotedAttribute(String attribute) {

        this.attribute = attribute;
    }

    @Override
    public String toString() {
        return attribute;
    }

    @Override
    public String getBuildCode() {
        return attribute.replace("\"", "\\\"");
    }
}
