import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    private static int i = 1;

    public static void takeScreenshotOnFailure(WebDriver driver, ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            try {
                File directory = new File("./screenshots/");
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String screenshotPath = "screenshots/" + result.getName() + "_" + timestamp + "_" + i + ".png";

                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(src, new File(screenshotPath));

                System.out.println("Screenshot saved: " + screenshotPath);
                i++;
            } catch (IOException e) {
                System.err.println("Failed to save screenshot: " + e.getMessage());
            }
        }
    }



    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            File directory = new File("./screenshots/");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File("./screenshots/" + fileName + ".png"));
            System.out.println("Screenshot saved: " + fileName + ".png");
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
        }
    }


}
