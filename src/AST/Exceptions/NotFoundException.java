package AST.Exceptions;

public class NotFoundException extends Exception {
    public NotFoundException(String name) {
        super(name + " is not found");
    }
}
