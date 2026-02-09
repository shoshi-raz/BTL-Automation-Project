package enums;

public enum Menu {


    RIGHTS("ctl00_Topmneu_BenefitsHyperLink"),
    KITSBAOT("ctl00_Topmneu_HyperLink3"),
    MONEY("ctl00_Topmneu_InsuranceHyperLink"),
    CONCAT("ctl00_Topmneu_ContactsHyperLink");
    String menuItem;

    Menu(String mainMenuItem) {
        this.menuItem = mainMenuItem;
    }

    public String getMenuItem() {
        return menuItem;
    }
}
