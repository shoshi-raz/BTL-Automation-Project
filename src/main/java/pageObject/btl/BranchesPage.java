package pageObject.btl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BranchesPage extends BtlBasePage {

    @FindBy(css = ".snifRashi")
    private WebElement firstBranch;

    @FindBy(xpath = "//*[contains(text(), 'כתובת')]")
    private WebElement addressLabel;

    @FindBy(xpath = "//*[contains(text(), 'קבלת קהל')]")
    private WebElement receptionLabel;

    @FindBy(xpath = "//*[contains(text(), 'מענה טלפוני')]")
    private WebElement phoneLabel;

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstBranch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(firstBranch)).click();
    }

    private boolean isElementVisible(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddressVisible() {
        return isElementVisible(addressLabel);
    }

    public boolean isReceptionVisible() {
        return isElementVisible(receptionLabel);
    }

    public boolean isPhoneVisible() {
        return isElementVisible(phoneLabel);
    }
}