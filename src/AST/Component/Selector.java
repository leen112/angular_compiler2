package AST.Component;

import AST.Expression.Component;

import java.util.List;

public class Selector extends ComponentInfo {
    String Selector;

    public Selector(String selector) {
        Selector = selector;
    }

    public Selector() {
    }

    public String getSelector() {
        return Selector;
    }

    public void setSelector(String selector) {
        Selector = selector;
    }

    @Override
    public String toString() {
        return "Selector : " + Selector ;
    }

    @Override
    public String toCode() {
        return "";
    }
}
