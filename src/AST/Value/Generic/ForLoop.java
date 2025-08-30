package AST.Value.Generic;

import AST.Expression.Generic;

import java.util.List;

public class ForLoop extends Generic {
    String let,of;
    ForBody forBody;

    public ForLoop(String let, String of, ForBody forBody) {
        this.let = let;
        this.of = of;
        this.forBody = forBody;
    }

    public String getLet() {
        return let;
    }

    public void setLet(String let) {
        this.let = let;
    }

    public String getOf() {
        return of;
    }

    public void setOf(String of) {
        this.of = of;
    }

    public ForBody getForBody() {
        return forBody;
    }

    public void setForBody(ForBody forBody) {
        this.forBody = forBody;
    }

    @Override
    public String toString() {
        return "for(let "+let+ " of " + of + ")" + forBody;
    }

    @Override
    public String getCode() {
        return "for(let "+let+ " of " + of + ")" + forBody.getCode();
    }
}
