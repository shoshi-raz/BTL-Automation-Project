package pageObject.btl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObject.btl.BtlBasePage;

import java.time.Duration;

public class InsuranceCalculatorPage extends BtlBasePage {

    // שלב ראשון
    @FindBy(id="ct100_ct143_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ct100_InsuranceNotSachirWizard_rdb_employeType_2")
    private WebElement yeshivaStudentRadio;
    @FindBy(id="ct100_ct143_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ct100_InsuranceNotSachirWizard_rdb_Gender_0")
    private WebElement gender;
    @FindBy(id="ct100_ct143_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ct100_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date")
    private WebElement birthDateField;

    @FindBy(id="ct100_ct143_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ct100_InsuranceNotSachirWizard_StartNavigationTemplateContainerID_StartNextButton")
    private WebElement nextBtn;

    // שלב שני
    @FindBy(id="ct100_ct143_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ct100_InsuranceNotSachirWizard_rdb_GetNechut_1")
    private WebElement disabilityNoRadio;

    // שלב סיום - תוצאות
    @FindBy(css = ".CalcResult li strong")
    private WebElement finalAmount;;

    @FindBy(id = "header")
    private WebElement headerCheck;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillStepOne(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(yeshivaStudentRadio)).click();
        wait.until(ExpectedConditions.elementToBeClickable(gender)).click();
        birthDateField.sendKeys(date);

        nextBtn.click();
    }

    public void fillStepTwo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(disabilityNoRadio)).click();
        nextBtn.click();
    }

    public String getTotalInsuranceAmount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(finalAmount)).getText();
    }

    public String getHeader(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(headerCheck)).getText();    }
}
