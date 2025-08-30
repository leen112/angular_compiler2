package AST.Value.HtmlTags;

import AST.Node;
import AST.WithChildrenNode;

abstract public class HtmlTags extends Node implements WithChildrenNode {
    public abstract String getBuildCode();
}
