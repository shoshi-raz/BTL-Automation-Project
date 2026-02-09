import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.btl.HomePage;
import pageObject.btl.UnemploymentPage;
import pageObject.btl.UnemploymentCalculatorPage;
import enums.Menu;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UnemploymentTest extends BaseTest {

    @Test
    @DisplayName("תסריט אבטלה: חישוב דמי אבטלה ובדיקת תוצאות")
    public void testUnemploymentCalculatorFlow() {
        HomePage homePage = new HomePage(driver);

        // 1. ניווט: קצבאות והטבות -> אבטלה
        homePage.navigate(Menu.KITSBAOT, "אבטלה");
        UnemploymentPage unempPage = new UnemploymentPage(driver);

        unempPage.goToCalculators();
        UnemploymentCalculatorPage calculator = unempPage.startAmountCalculator();

        String lastMonthDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        calculator.fillStepOne(lastMonthDate);

        Assertions.assertTrue(calculator.getHeaderText().contains("צעד שני"), "לא הגענו לשלב שני");

        calculator.fillSalaries("10000");

        Assertions.assertAll("בדיקת הופעת שדות תוצאה",
                () -> Assertions.assertTrue(calculator.areResultsVisible(), "חלק מנתוני התוצאה לא מופיעים!")
        );
    }
}