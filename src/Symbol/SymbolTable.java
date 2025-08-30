package Symbol;

import AST.*;
import AST.Exceptions.*;
import AST.Value.Generic.VariableDeclaration;
import AST.Value.HtmlTags.attribute.NgForStatement;
import AST.Value.HtmlTags.attribute.NgIfStatement;
import AST.Variables.Enums.VarStoreType;
import AST.Variables.VariableName;

import java.util.*;

abstract public class SymbolTable {

    Map<String, Node> table = new HashMap<>();

    List<SymbolTable> children = new ArrayList<>();

    SymbolTable parent = null;

    Map<Node, SymbolTable> nodeScope = new HashMap<Node, SymbolTable>();

    static final HashSet<String> names = new HashSet<>();


    int depth = 0;

    abstract public void add(Node node) throws Exception;

    abstract public void check(Node node) throws Exception;

    abstract SymbolTable createChild();

    SymbolTable getScopeOf(Node node) {

        return nodeScope.get(node);
    }


    private static class NamingTable extends SymbolTable {

        NamingTable parent;

        @Override
        NamingTable createChild() {
            NamingTable child = new NamingTable();
            child.depth = depth + 1;
            child.nodeScope = nodeScope;
            child.parent = this;
            return child;
        }

        public void add(Node node) throws Exception {
            if (node instanceof DeclerationNode) {
                DeclerationNode declerationNode = (DeclerationNode) node;

                if (table.containsKey(declerationNode.getName())) {

                    Node old = table.get(declerationNode.getName());
                    if (old instanceof VariableDeclaration && node instanceof VariableDeclaration) {
                        if (((VariableDeclaration) old).getVariableName().getStoreType() == VarStoreType.Const)
                            throw new ConstException(declerationNode.getName());

                        if (declerationNode.getClass() == VariableDeclaration.class && ((VariableDeclaration) declerationNode).getVariableName().getStoreType() != null)
                            throw new DoublecatedNameException(declerationNode.getName());

                        return;
                    }
                    throw new DoublecatedNameException(declerationNode.getName());
                }
                table.put(declerationNode.getName(), node);
                names.add(declerationNode.getName());
                //System.out.println(table.keySet() + " d " + depth);
            }
            if (node instanceof VariableName variable) {

//                VariableName variable = (VariableName) node;
//                if (table.containsKey(variable.getName())) {
//                    throw new DoublecatedNameException(variable.getName());
//                }
//                table.put(variable.getName(), node);
//                //System.out.println(table.keySet() + " d " + depth);
                names.add(variable.getName());
            }
            if (node instanceof WithChildrenNode) {
                SymbolTable subTable = createChild();
                children.add(subTable);
                WithChildrenNode withChildrenNode = (WithChildrenNode) node;
                for (Node n : withChildrenNode.getChildren())
                    subTable.add(n);
            }
            if (node instanceof NamedNode named) {
                nodeScope.put(node, this);
                names.add(named.getName());
            }
        }

        public void check(Node node) throws NotFoundException {
            NamingTable nodeTable = (NamingTable) getScopeOf(node);
            if (nodeTable != null) {
                nodeTable.checkInScope(node);
                return;
            }

            if (node instanceof WithChildrenNode) {
                for (var child : ((WithChildrenNode) node).getChildren()) {
                    check(child);
                }
            }


        }

        private void checkInScope(Node node) throws NotFoundException {

            if (node instanceof NamedNode) {
                NamedNode namedNode = (NamedNode) node;
                if (table.containsKey(namedNode.getName())) {
                    return;
                } else if (parent != null) {
                    parent.checkInScope(node);
                } else {
                    throw new NotFoundException(namedNode.getName());
                }
            }
            if (node instanceof WithChildrenNode) {
                WithChildrenNode withChildrenNode = (WithChildrenNode) node;
                for (Node n : withChildrenNode.getChildren())
                    checkInScope(n);
            }
        }

    }

    private static class FunctionTable extends SymbolTable {

        FunctionTable parent;

        @Override
        FunctionTable createChild() {
            FunctionTable child = new FunctionTable();
            child.depth = depth + 1;
            child.nodeScope = nodeScope;
            child.parent = this;
            return child;
        }

        public void add(Node node) throws Exception {
            if (node instanceof FunctionDeclerationNode) {
                FunctionDeclerationNode functionDeclerationNode = (FunctionDeclerationNode) node;
                if (table.containsKey(functionDeclerationNode.getName())) {
                    throw new DoublecatedNameException(functionDeclerationNode.getName());
                }
                table.put(functionDeclerationNode.getName(), node);
            }
            if (node instanceof WithChildrenNode) {
                SymbolTable subTable = createChild();
                children.add(subTable);
                WithChildrenNode withChildrenNode = (WithChildrenNode) node;
                for (Node n : withChildrenNode.getChildren())
                    subTable.add(n);
            }
            if (node instanceof FunctionCallNode) {

                nodeScope.put(node, this);

            }
        }

        public void check(Node node) throws NotFunctionException, PramsException {
            if (node instanceof WithChildrenNode) {
                for (var child : ((WithChildrenNode) node).getChildren()) {
                    check(child);
                }
                return;
            }
            FunctionTable nodeTable = (FunctionTable) getScopeOf(node);
            if (nodeTable != null)
                nodeTable.checkInScope(node);
        }

        private void checkInScope(Node node) throws NotFunctionException, PramsException {
            if (node instanceof FunctionCallNode) {
                FunctionCallNode functionCallNode = (FunctionCallNode) node;
                if (table.containsKey(functionCallNode.getName())) {
                    FunctionDeclerationNode declerationNode = (FunctionDeclerationNode) table.get(functionCallNode.getName());
                    if (declerationNode.getPrams() != functionCallNode.getPrams())
                        throw new PramsException(functionCallNode + " prams error");
                    return;
                } else if (parent != null) {
                    parent.checkInScope(node);
                } else {

                    throw new NotFunctionException(functionCallNode.getName());
                }
            }
            if (node instanceof WithChildrenNode) {
                WithChildrenNode withChildrenNode = (WithChildrenNode) node;
                for (Node n : withChildrenNode.getChildren())
                    checkInScope(n);
            }
        }

    }


    public static SymbolTable getNaming() {
        return new NamingTable();
    }

    public static FunctionTable getFunction() {
        return new FunctionTable();
    }

    public static NgIfTable getNgIfTable() {
        return new NgIfTable();
    }

    public static NgForTable getNgForTable() {
        return new NgForTable();
    }


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append(depth).append("\n");
        for (var x : table.keySet()) {
            builder.append(x).append("\n");
        }
        for (var x : children) {
            builder.append(x);
        }

        return builder.toString();
    }

    private static class NgIfTable extends SymbolTable {


        @Override
        NgIfTable createChild() {
            return new NgIfTable();
        }

        public void add(Node node) throws NgIfException {

            if (node instanceof NgIfStatement ngIf) {
                if (ngIf.getValue() instanceof NamedNode name) {
                    if (!names.contains(name.getName())) {
                        throw new NgIfException(name.getName());
                    }
                }
                if (ngIf.getValue() instanceof WithChildrenNode childrenNode) {
                    for (var child : childrenNode.getChildren()) {
                        if (child instanceof NamedNode name) {
                            if (!names.contains(name.getName())) {
                                throw new NgIfException(name.getName());
                            }
                        }
                    }
                }

            } else {
                if (node instanceof WithChildrenNode withChildren) {
                    for (var child : withChildren.getChildren()) {
                        add(child);
                    }
                }
            }
        }

        public void check(Node node) throws NgIfException {

        }


    }

    private static class NgForTable extends SymbolTable {


        @Override
        NgIfTable createChild() {
            return new NgIfTable();
        }

        public void add(Node node) throws NgIfException {

            if (node instanceof NgForStatement ngFor) {

                if (!names.contains(ngFor.getID2())) {
                    throw new NgForException(ngFor.getID2());
                }


            } else {
                if (node instanceof WithChildrenNode withChildren) {
                    for (var child : withChildren.getChildren()) {
                        add(child);
                    }
                }
            }
        }

        public void check(Node node) throws NgIfException {

        }


    }
}
