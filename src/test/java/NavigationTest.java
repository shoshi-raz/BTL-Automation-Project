import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pageObject.btl.HomePage;
import enums.Menu;

public class NavigationTest extends BaseTest {

    @ParameterizedTest(name = "בדיקת ניווט לדף: {1}")
    @CsvSource({
            "אבטלה, אבטלה",
            "אזרח ותיק (קצבת זקנה), אזרח ותיק (זקנה)",
            "ילדים, קצבת ילדים",
            "נכות כללית, נכות כללית",
            "דמי לידה, דמי לידה"
    })
    public void testMultiplePagesNavigation(String subMenu, String expectedBreadcrumb) {
        HomePage homePage = new HomePage(driver);

        homePage.navigate(Menu.KITSBAOT, subMenu);

        String actualBreadcrumb = homePage.getBreadcrumbText();

        Assertions.assertTrue(actualBreadcrumb.contains(expectedBreadcrumb),
                "הניווט נכשל! בדף " + subMenu + " ציפינו ל-" + expectedBreadcrumb + " אך נמצא: " + actualBreadcrumb);
    }
}