package AST.Component;

import AST.Expression.Component;

import java.util.List;

public class Standalone extends ComponentInfo {
    boolean Standalone;

    public Standalone() {
    }

    public Standalone(boolean standalone) {
        Standalone = standalone;
    }

    public boolean getStandalone() {
        return Standalone;
    }

    public void setStandalone(boolean standalone) {
        Standalone = standalone;
    }

    @Override
    public String toString() {
        return "Standalone : " + Standalone;
    }

    @Override
    public String toCode() {
        return "";
    }
}
