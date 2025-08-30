package AST.Variables.Enums;

public enum VarStoreType {
    Const,Let,Var;

    @Override
    public String toString() {
        switch (this) {
            case Const -> {
                return "const";
            }
            case Let -> {
                return "let";
            }
            case Var -> {
                return "var";
            }
        }
        return "";
    }
}
