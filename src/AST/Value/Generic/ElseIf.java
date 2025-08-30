package AST.Value.Generic;

import AST.Expression.Generic;
import AST.Value.Value;

import java.util.List;

public class ElseIf extends If {
    public ElseIf(Value condition, List<Generic> genericList) {
        super(condition, genericList);
    }

    @Override
    public String getCode() {
        return "\nelse " + super.getCode();
    }
}
