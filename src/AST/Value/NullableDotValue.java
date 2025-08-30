package AST.Value;

public class NullableDotValue extends ValueDotValue{

    public NullableDotValue(Value value, Value dotValue) {
        super(value, dotValue);
    }

    @Override
    public String toString() {
        return value + "?. " + dotValue;
    }
}
