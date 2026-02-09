package extensions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import report.ExtentReportManager;
import report.ExtentTestManager;

import java.lang.reflect.Field;

public class ExtentReportExtension implements BeforeTestExecutionCallback, AfterTestExecutionCallback, AfterAllCallback {

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        // יצירת הטסט בדוח - משתמש במנהלים שנמצאים איתו ב-Main
        String testName = context.getDisplayName();
        ExtentTest test = ExtentReportManager.getExtent().createTest(testName);
        ExtentTestManager.setTest(test);
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {
        // בדיקה אם הטסט נכשל
        if (context.getExecutionException().isPresent()) {
            ExtentTest test = ExtentTestManager.getTest();
            String errorMessage = context.getExecutionException().get().getMessage();
            test.fail("הטסט נכשל: " + errorMessage);

            // חילוץ הדרייבר מהטסט (שנמצא בתיקיית Test) לצורך צילום מסך
            Object testInstance = context.getRequiredTestInstance();
            try {
                // חיפוש שדה הדרייבר במחלקת הטסט
                Field driverField = testInstance.getClass().getSuperclass().getDeclaredField("driver");
                driverField.setAccessible(true);
                WebDriver driver = (WebDriver) driverField.get(testInstance);

                if (driver != null) {
                    String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                    test.fail("צילום מסך של הכישלון:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
                }
            } catch (Exception e) {
                test.info("לא ניתן היה לבצע צילום מסך: " + e.getMessage());
            }
        }
    }

    @Override
    public void afterAll(ExtensionContext context) {
        // סגירת הדוח ושמירתו
        ExtentReportManager.getExtent().flush();
    }
}