package AST.Value;

import AST.*;

import java.util.ArrayList;
import java.util.List;

public class FunctionDeclaration extends Value implements WithChildrenNode, DeclerationNode , FunctionDeclerationNode {
    String ID;
    FunctionBody functionBody;


    @Override
    public int getPrams() {
        return functionBody.getVariableNameList().size();
    }

    @Override
    public String getName() {
        return ID;
    }

    @Override
    public List<Node> getChildren() {
        List l = new ArrayList();
        l.add(functionBody);
        return l;
    }

    public FunctionDeclaration(String ID, FunctionBody functionBody) {
        this.ID = ID;
        this.functionBody = functionBody;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public FunctionBody getFunctionBody() {
        return functionBody;
    }

    public void setFunctionBody(FunctionBody functionBody) {
        this.functionBody = functionBody;
    }

    @Override
    public String toString() {
        return "FunctionDeclaration{" +
                "ID='" + ID + '\'' +
                ", functionBody=" + functionBody +
                '}';
    }

    @Override
    public String getCode() {
        return "function "+ ID + " "+ functionBody.getCode() ;
    }
}
