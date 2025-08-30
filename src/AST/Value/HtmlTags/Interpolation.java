package AST.Value.HtmlTags;

import AST.Node;
import AST.Value.Value;

import java.util.List;

public class Interpolation extends HtmlTags{
    List<Value> values;

    public List<Value> getValues() {
        return values;
    }

    public void setValues(List<Value> values) {
        this.values = values;
    }

    public Interpolation(List<Value> values) {
        this.values = values;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        for(var val : values){
            builder.append("result += ").append(val.getCode()).append(";\n");
        }

        return builder.toString();
    }

    @Override
    public String getBuildCode() {
        return toString();
    }

    @Override
    public List<Node> getChildren() {
        return List.of();
    }
}
