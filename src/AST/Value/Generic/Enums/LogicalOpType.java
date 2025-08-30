package AST.Value.Generic.Enums;

public enum LogicalOpType {
    LessThanEquals
         , GreaterThanEquals
         , Equals_
         , NotEquals
         , IdentityEquals
         , IdentityNotEquals
         , BitAnd
         , BitXOr
         , BitOr
         , And
         , Or
    ;

    public static LogicalOpType fromString(String data){
        if(data.equals("LessThanEquals")){
            return LessThanEquals;
        }
        if(data.toLowerCase().equals("GreaterThanEquals")){
            return GreaterThanEquals;
        }
        if(data.toLowerCase().equals("Equals_")){
            return Equals_;
        }
        if(data.toLowerCase().equals("NotEquals")){
            return NotEquals;
        }
        if(data.toLowerCase().equals("IdentityEquals")){
            return IdentityEquals;
        }
        if(data.toLowerCase().equals("IdentityNotEquals")){
            return IdentityNotEquals;
        }
        if(data.toLowerCase().equals("BitAnd")){
            return BitAnd;
        }
        if(data.toLowerCase().equals("BitXOr")){
            return BitXOr;
        }
        if(data.toLowerCase().equals("BitOr")){
            return BitOr;
        }
        if(data.toLowerCase().equals("And")){
            return And;
        }
        return Or;
    }
}
