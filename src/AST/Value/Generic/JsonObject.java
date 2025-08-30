package AST.Value.Generic;

import AST.Node;
import AST.Value.Value;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JsonObject extends Value implements WithChildrenNode {


    @Override
    public List<Node> getChildren() {
        return new ArrayList(valueMap.values());
    }

    public final Map<String,Value> valueMap;

    public JsonObject(Map<String,Value> valueMap) {
        this.valueMap = valueMap;
    }

    @Override
    public String toString() {
        return valueMap.toString();
    }

    @Override
    public String getCode() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        boolean first = true;
        for (Map.Entry<String, Value> entry : valueMap.entrySet()) {
            if (!first) {
                sb.append(", ");
            }
            first = false;

            sb.append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue().getCode());
        }

        sb.append("}");
        return sb.toString();
    }
}
