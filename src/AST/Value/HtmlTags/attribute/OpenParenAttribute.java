package AST.Value.HtmlTags.attribute;

import AST.Value.Value;

public class OpenParenAttribute extends Attribute{
    String name;
    Value value;


    public OpenParenAttribute(String name, Value value) {
        this.name = name;
        this.value = value;
    }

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

    @Override
    public String getBuildCode() {
        var res =  "onclick =\\\"\";\n";
        res += "var i = caller(()=>" + value.getCode() + ");\n";
        res += "result += \"callList[\"+i+\"]()\";\n";
        res += "result += \"\\\"";
        return res;
    }

}
