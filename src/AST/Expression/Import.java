package AST.Expression;

import AST.Expression.Enums.ImportType;

public class Import extends Expression{

    ImportType type;
    String id = null; // could be null
    String from;

    public Import(ImportType type, String id, String from) {
        this.type = type;
        this.id = id;
        this.from = from;
    }

    public Import() {
    }

    public ImportType getType() {
        return type;
    }

    public void setType(ImportType type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    @Override
    public String toString() {
        return "Import : " + type + " ,from : " + from + " id : " + id ;
    }
}
