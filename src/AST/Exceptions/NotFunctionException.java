package AST.Exceptions;

public class NotFunctionException extends Exception{

    public NotFunctionException(String name) {
        super(name + " is not a function");
    }

}
