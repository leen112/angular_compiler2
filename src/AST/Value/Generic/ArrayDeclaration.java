package AST.Value.Generic;

import AST.DeclerationNode;
import AST.Expression.Generic;
import AST.NamedNode;
import AST.Node;
import AST.Value.ArrayInfo;
import AST.Value.Value;
import AST.Variables.VariableName;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class ArrayDeclaration extends Generic implements DeclerationNode {

    VariableName name;
    ArrayInfo arrayInfo;

    @Override
    public String getName() {
        return name.getName();
    }


    public ArrayDeclaration(VariableName name, ArrayInfo arrayInfo) {
        this.name = name;
        this.arrayInfo = arrayInfo;
    }

    public VariableName getVarName() {
        return name;
    }

    public void setName(VariableName name) {
        this.name = name;
    }

    public ArrayInfo getArrayInfo() {
        return arrayInfo;
    }

    public void setArrayInfo(ArrayInfo arrayInfo) {
        this.arrayInfo = arrayInfo;
    }

    @Override
    public String toString() {
        return name + "[] = " + arrayInfo;
    }

    @Override
    public String getCode() {
        return name.getName() + " = " + arrayInfo.getCode();
    }
}
