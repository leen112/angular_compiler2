package AST.Variables;

import AST.Node;
import AST.Variables.Enums.VarStoreType;
import AST.DeclerationNode;

public class VariableName extends Node implements DeclerationNode {

    VarStoreType storeType = null; // null
    String id;
    String dataType;

    public VariableName(VarStoreType storeType, String id, String dataType) {
        this.storeType = storeType;
        this.id = id;
        this.dataType = dataType;
    }

    public VariableName() {
    }

    public VarStoreType getStoreType() {
        return storeType;
    }

    public void setStoreType(VarStoreType storeType) {
        this.storeType = storeType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    @Override
    public String getName() {
        return id;
    }

    @Override
    public String toString() {
        return storeType + " " + id;
    }

    public String getCode() {
        return (storeType != null ? storeType : "") + " " + id;
    }
}
