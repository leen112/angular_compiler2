package AST.Value;

public class StringValue extends Value{

    public final String value;

    public StringValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public String getCode() {
        return  ensureQuoted(value);
    }

    private String ensureQuoted(String input) {
        if (input == null) {
            return null;
        }


        if (input.startsWith("\"") && input.endsWith("\"")) {
            return input; // جاهز أصلاً
        }

        return "\"" + input + "\"";
    }
}
