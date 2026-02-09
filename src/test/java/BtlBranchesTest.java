
import extensions.ExtentReportExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pageObject.btl.HomePage;
import pageObject.btl.BranchesPage;
import report.ExtentTestManager;

// תסריט עם דיווחים
@ExtendWith(ExtentReportExtension.class)
public class BtlBranchesTest extends BaseTest {

    @Test
    @DisplayName("תסריט 5: בדיקת הופעת פרטי מידע בסניף (כתובת, קבלת קהל, טלפון)")
    public void testBranchInformationDetails() {

        ExtentTestManager.getTest().info("ניווט לדף הבית ולחיצה על כפתור סניפים");
        HomePage homePage = new HomePage(driver);
        BranchesPage branchesPage = homePage.goToBranches();

        ExtentTestManager.getTest().info("בחירת הסניף הראשון המופיע ברשימה");
        branchesPage.selectFirstBranch();

        ExtentTestManager.getTest().info("בדיקת ויזואליות של שדות חובה: כתובת, קבלת קהל ומענה טלפוני");

        Assertions.assertAll("בדיקת הצגת שדות חובה בסניף",
                () -> {
                    Assertions.assertTrue(branchesPage.isAddressVisible(), "המידע 'כתובת' לא מופיע בדף");
                    ExtentTestManager.getTest().pass("שדה 'כתובת' מופיע כנדרש");
                },
                () -> {
                    Assertions.assertTrue(branchesPage.isReceptionVisible(), "המידע 'קבלת קהל' לא מופיע בדף");
                    ExtentTestManager.getTest().pass("שדה 'קבלת קהל' מופיע כנדרש");
                },
                () -> {
                    Assertions.assertTrue(branchesPage.isPhoneVisible(), "המידע 'מענה טלפוני' לא מופיע בדף");
                    ExtentTestManager.getTest().pass("שדה 'מענה טלפוני' מופיע כנדרש");
                }
        );

        ExtentTestManager.getTest().pass("הטסט הסתיים בהצלחה: כל פרטי הסניף מוצגים");
    }
}