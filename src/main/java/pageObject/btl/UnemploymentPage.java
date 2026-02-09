package pageObject.btl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UnemploymentPage extends BtlBasePage {

    @FindBy(linkText = "למחשבוני דמי אבטלה")
    private WebElement calculatorsLink;

    @FindBy(partialLinkText = "חישוב דמי אבטלה")
    private WebElement amountCalculatorLink;

    public UnemploymentPage(WebDriver driver) {
        super(driver);
    }

    public void goToCalculators() {
        calculatorsLink.click();
    }

    public UnemploymentCalculatorPage startAmountCalculator() {
        amountCalculatorLink.click();
        return new UnemploymentCalculatorPage(driver);
    }
}