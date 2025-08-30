package AST.Exceptions;

public class NgIfException extends RuntimeException {
    public NgIfException(String name) {
        super("Ng if error , no variable " + name);
    }
}
