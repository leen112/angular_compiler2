package AST.Expression;

import AST.Component.ComponentInfo;
import AST.Component.Styles;
import AST.Node;
import AST.WithChildrenNode;

import java.util.ArrayList;
import java.util.List;

public class Component extends Expression implements WithChildrenNode{
    List<ComponentInfo> componentInfoList;

    public Component() {
        componentInfoList = new ArrayList<>();
    }



    public List<ComponentInfo> getComponentInfoList() {
        return componentInfoList;
    }

    public void addComponentInfoToList(ComponentInfo componentInfo) {
        componentInfoList.add(componentInfo);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Component : \n");

        for(ComponentInfo e:componentInfoList)
            builder.append("\t").append(e).append("\n");

        return builder.toString();
    }


    public String getStyle(){
        String res = "";

        for(var info:componentInfoList){
            if(info instanceof Styles){
                res = ((Styles) info).getStyleUrls();

            }
        }
        return res;
    }

    public String getBuildCode() {
        StringBuilder builder = new StringBuilder();
        builder.append("var callList = [];\n" +
                "var inx = 0;\n" +
                "function caller(fun){\n" +
                "    callList.push(fun);\n" +
                "    return inx ++;\n" +
                "}\n");
        builder.append("function build(){\nvar result = '';");
        for(var info:componentInfoList){
            if(info instanceof Styles){
                continue;
            }

            builder.append(info.toCode()).append("\n");

        }
        builder.append("\n");

        builder.append("document.getElementById(\"body\").innerHTML = result;\n}\n");
        builder.append("\nbuild();\n");



        return builder.toString();

    }

    @Override
    public List<Node> getChildren() {
        return List.copyOf(componentInfoList);
    }
}
