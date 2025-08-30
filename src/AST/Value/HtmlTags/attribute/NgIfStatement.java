package AST.Value.HtmlTags.attribute;

import AST.Value.Value;

public class NgIfStatement extends Attribute {
    Value value;

    public NgIfStatement(Value value) {
        this.value = value;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "*ngIf=" + value;
    }

    @Override
    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();

        builder.append("if(").append(value.getCode()).append("){\n HTML;}\n");


        return builder.toString();

    }
}
