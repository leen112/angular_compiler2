package AST.Variables;

import AST.Node;
import AST.Variables.Enums.DataTypeStore;

public class DataType extends Node {
DataTypeStore dataTypeStore;

    public DataTypeStore getDataTypeStore() {
        return dataTypeStore;
    }

    public void setDataTypeStore(DataTypeStore dataTypeStore) {
        this.dataTypeStore = dataTypeStore;
    }
}
