import extensions.ExtentReportExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pageObject.btl.HomePage;
import pageObject.btl.InsuranceFeesPage;
import pageObject.btl.InsuranceCalculatorPage;
import enums.Menu;
import report.ExtentTestManager;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@ExtendWith(ExtentReportExtension.class)
public class InsuranceCalculatorTest extends BaseTest {

    @Test
    @DisplayName("בדיקת מחשבון - בחור ישיבה")
    public void testYeshivaStudentCalculation() {
        // שלב 1: כניסה לאתר וניווט
        ExtentTestManager.getTest().info("ניווט לדף דמי ביטוח לאומי דרך תפריט כספים");
        HomePage homePage = new HomePage(driver);
        homePage.navigate(Menu.MONEY, "דמי ביטוח לאומי");

        // שלב 2: מעבר למחשבון
        ExtentTestManager.getTest().info("מעבר לדף מחשבון לחישוב דמי ביטוח");
        InsuranceFeesPage feesPage = new InsuranceFeesPage(driver);
        InsuranceCalculatorPage calculatorPage = feesPage.goToInsuranceCalculator();

        // שלב 3:  צעד ראשון - תאריך לידה
        String birthDate = LocalDate.now().minusYears(20).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        ExtentTestManager.getTest().info("מילוי צעד ראשון: הזנת תאריך לידה " + birthDate + " ובחירה בתלמיד ישיבה");
        calculatorPage.fillStepOne(birthDate);

        // מעבר לצעד שני
        String stepTitle = calculatorPage.getHeader();
        ExtentTestManager.getTest().info("בדיקת כותרת הדף למעבר לצעד שני");
        Assertions.assertTrue(stepTitle.contains("צעד שני"),
                "הטסט נכשל: הכותרת לא מעידה על הגעה לצעד שני. נמצא: " + stepTitle);
        ExtentTestManager.getTest().pass("עבר בהצלחה לצעד שני");

        // שלב 4: מילוי צעד שני
        ExtentTestManager.getTest().info("מילוי צעד שני: בחירה באי קבלת קצבת נכות");
        calculatorPage.fillStepTwo();

        //  הגעה לסיכום
        stepTitle = calculatorPage.getHeader();
        ExtentTestManager.getTest().info("בדיקת כותרת הדף להגעה לשלב הסיום");
        Assertions.assertTrue(stepTitle.contains("סיום"),
                "הטסט נכשל: הכותרת לא מעידה על הגעה לסיום. נמצא: " + stepTitle);
        ExtentTestManager.getTest().pass("הגעה לשלב סיום החישוב בוצעה בהצלחה");

        // שלב 5: בדיקת הסכום
        ExtentTestManager.getTest().info("בדיקת סכום דמי הביטוח הסופי בתוצאות");
        String total = calculatorPage.getTotalInsuranceAmount();

        Assertions.assertTrue(total.contains("171"), "הסכום הסופי לא תואם! נמצא: " + total);

        // דיווח סופי
        ExtentTestManager.getTest().pass("החישוב הסתיים בהצלחה. הסכום שנמצא: " + total);
    }
}