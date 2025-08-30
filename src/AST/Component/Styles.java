package AST.Component;

public class Styles extends ComponentInfo {
    String StyleUrls;



    public Styles(String styleUrls) {
        StyleUrls = styleUrls;
    }

    public String getStyleUrls() {
        return StyleUrls;
    }

    public void setStyleUrls(String styleUrls) {
        StyleUrls = styleUrls;
    }

    @Override
    public String toCode() {
        return StyleUrls;
    }
}
