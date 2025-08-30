package AST.Exceptions;

public class DoublecatedNameException extends Exception{

    public DoublecatedNameException(String name) {
        super(name + " is doublecated");
    }

}
