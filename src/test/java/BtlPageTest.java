
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObject.btl.BranchesPage;
import pageObject.btl.HomePage;

public class BtlPageTest extends BaseTest {

    @Test
    @DisplayName("בדיקת חיפוש - חישוב סכום דמי לידה ליום")
    public void testSearchMaternityAllowance() {
        HomePage homePage = new HomePage(driver);

        String searchTerm = "חישוב סכום דמי לידה ליום";

        homePage.search(searchTerm);

        String actualTitle = homePage.getHeaderText();

        Assertions.assertTrue(actualTitle.contains(searchTerm),
                "הכותרת לא תואמת! נמצא: " + actualTitle);
    }

    @Test
    @DisplayName("תסריט 4: כניסה לדף סניפים ובדיקת כותרת")
    public void testNavigateToBranches() {
        HomePage homePage = new HomePage(driver);

        BranchesPage branchesPage = homePage.goToBranches();

        String expectedTitle = "סניפים וערוצי שירות";

        String actualTitle = driver.getTitle();

        Assertions.assertTrue(actualTitle.contains(expectedTitle),
                "הדף לא נטען כראוי! כותרת הדף שנמצאה: " + actualTitle);
    }
}