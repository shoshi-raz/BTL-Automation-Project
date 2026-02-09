package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import enums.Menu;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BtlBasePage extends BasePage {

    @FindBy(id = "TopQustions")
    private WebElement searchInput;

    @FindBy(id = "ct100_SiteHeader_reserve_btnSearch")
    private WebElement searchBtn;

    @FindBy(linkText = "סניפים וערוצי שירות")
    private WebElement branchesBtn;

    @FindBy(css = "#results h2")
    private WebElement searchResultsHeader;

    @FindBy(css = ".active.breadcrumb-item")
    private WebElement breadcrumbActiveItem;


    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public void navigate(Menu menuItem, String subMenu) {
        driver.findElement(By.id(menuItem.getMenuItem())).click();
        driver.findElement(By.linkText(subMenu)).click();
    }

    public void search(String text) {
        searchInput.clear();
        searchInput.sendKeys(text);
        searchBtn.click();
    }

    public BranchesPage goToBranches() {
        branchesBtn.click();
        return new BranchesPage(driver);
    }

    public String getHeaderText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(searchResultsHeader));

        return searchResultsHeader.getText();
    }
    public String getBreadcrumbText() {
        return breadcrumbActiveItem.getText().trim();
    }

}