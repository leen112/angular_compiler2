package AST.Value;

public class PrimitiveValue extends Value{
    public final String value;

    public PrimitiveValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public String getCode() {
        return value;
    }
}
