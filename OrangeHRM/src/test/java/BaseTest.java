import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.ConfigLoader;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {



    protected WebDriver driver;
    WebDriverWait wait;
    //    protected final String baseUrl = "https://opensource-demo.orangehrmlive.com/";
   ConfigLoader configLoader;


    @BeforeClass
    public void setUp() {

        configLoader = new ConfigLoader("src/test/resources/config.properties");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("printing.print_preview_sticky_settings.appState",
                "{\"recentDestinations\":[{\"id\":\"Save as PDF\",\"origin\":\"local\",\"account\":\"\"}]," +
                        "\"selectedDestinationId\":\"Save as PDF\",\"version\":2}");
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--kiosk-printing");


        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void openURL() {
        driver.get(configLoader.getValue("url"));
    }



    @AfterMethod
    public void afterEachTest(ITestResult result) {
        ScreenshotUtil.takeScreenshotOnFailure(driver, result);
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


}


