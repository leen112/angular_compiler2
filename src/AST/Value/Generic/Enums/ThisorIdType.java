package AST.Value.Generic.Enums;

public enum ThisorIdType {
    // TODO remove
This, ID;
    public static ThisorIdType fromString(String data){
        if(data.equals("This")){
            return This;
        }
        return ID;
    }
}
