package AST.Expression.Enums;

public enum ImportType {
    Component , NgFor , NgIf , ID;

    public static ImportType fromString(String data){
        if(data.equals("Component")){
            return Component;
        }
        if(data.toLowerCase().equals("ngfor")){
            return NgFor;
        }
        if(data.toLowerCase().equals("ngif")){
            return NgFor;
        }
        return ID;
    }
}
