package pageObject.btl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_DynDatePicker_PiturimDate_Date")
    private WebElement stopWorkDateField;

    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_rdb_age_1")
    private WebElement ageField;

    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_StartNavigationTemplateContainerID_StartNextButton")
    private WebElement nextBtn;

    // שלב ב' - הכנסות (שימוש ב-List כדי למלא את כל השדות שנפתחו)
    @FindBy(className = "txtbox_sallary number zeroOrMoreAchnassot valid")
    private List<WebElement> salaryInputs;

    @FindBy(id = "ct100_ct143_g_b10a68d0_d106_4437_996c_5391c5305141_ct100_UnEmploymentWizard_StepNavigationTemplateContainerID_StepNextButton")
    private WebElement calculateBtn;

    @FindBy(id = "header")
    private WebElement headerCheck;
    // תוצאות
    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_lbl_AverageDaySal")
    private WebElement avgDailySalaryLabel;

    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_lbl_DayBenefit")
    private WebElement dailyAllowanceLabel;

    @FindBy(id="ct100_ct143_g_2ccdbe03_122a_4c30_928f_60300c0df306_ct100_AvtalaWizard_lbl_MonthBenefit")
    private WebElement monthlyAllowanceLabel;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillStepOne(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(stopWorkDateField)).sendKeys(date);
        wait.until(ExpectedConditions.visibilityOf(ageField)).click();
        nextBtn.click();
    }

    public void fillSalaries(String amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(salaryInputs));
        for (WebElement input : salaryInputs) {
            input.clear();
            input.sendKeys(amount);
        }
        calculateBtn.click();
    }
    public boolean areResultsVisible() {
        return avgDailySalaryLabel.isDisplayed() &&
                dailyAllowanceLabel.isDisplayed() &&
                monthlyAllowanceLabel.isDisplayed();
    }
    public String getHeader(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(headerCheck)).getText();    }
}