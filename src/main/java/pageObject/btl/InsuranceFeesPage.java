package pageObject.btl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsuranceFeesPage extends BtlBasePage {

    @FindBy(linkText = "מחשבון לחישוב דמי הביטוח")
    private WebElement calculatorLink;

    public InsuranceFeesPage(WebDriver driver) {
        super(driver);
    }

    public InsuranceCalculatorPage goToInsuranceCalculator() {
        calculatorLink.click();
        return new InsuranceCalculatorPage(driver);
    }
}