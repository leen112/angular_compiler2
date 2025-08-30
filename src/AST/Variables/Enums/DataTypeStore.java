package AST.Variables.Enums;

public enum DataTypeStore {
    StringType
       , Int
       , Boolean
       , Void
       , Any
       , ID
    ;

    public static DataTypeStore fromString(String data){
        if(data.equals("Sting")){
            return StringType;
        }
        if(data.toLowerCase().equals("Int")){
            return Int;
        }
        if(data.toLowerCase().equals("Boolean")){
            return Boolean;
        }
        if(data.toLowerCase().equals("Void")){
            return Void;
        }
        if(data.toLowerCase().equals("Any")){
            return Any;
        }
        return ID;
    }
}
