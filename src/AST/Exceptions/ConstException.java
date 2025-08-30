package AST.Exceptions;

public class ConstException extends Exception {
    public ConstException(String name) {
        super(name + " is const");
    }
}
