package AST.Exceptions;

public class NgForException extends RuntimeException {
    public NgForException(String name) {
        super("Ng for error , no variable " + name);
    }
}
