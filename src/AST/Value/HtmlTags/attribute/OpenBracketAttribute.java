package AST.Value.HtmlTags.attribute;

import AST.Value.Value;

import java.util.Random;

public class OpenBracketAttribute extends Attribute{
    String name;
    Value value;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public OpenBracketAttribute(String name, Value value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append(name).append("=\\\"");

        builder.append("\";\nresult += ");
        builder.append(value.getCode()).append(";");

        builder.append("\nresult += '\"';\nresult += \"");

        return builder.toString();
    }
}
