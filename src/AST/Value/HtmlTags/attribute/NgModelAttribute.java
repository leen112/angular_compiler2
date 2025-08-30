package AST.Value.HtmlTags.attribute;

public class NgModelAttribute extends Attribute{

    String name;

    @Override
    public String getBuildCode() {
        return "id = \\\"" + name + "\\\"";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NgModelAttribute(String name) {
        this.name = name;
    }
}
