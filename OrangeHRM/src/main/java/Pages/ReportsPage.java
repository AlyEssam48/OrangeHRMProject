package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReportsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By reportsLink = By.xpath("//a[text()='Reports']");
    private final By searchInput = By.xpath("//input[@placeholder='Type for hints...']");
    private final By searchBtn = By.xpath("//button[text()=' Search ']");
    private final By reportIcon = By.xpath("//i[@class='oxd-icon bi-file-text-fill']");
    private final By exportIcon = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div[1]/div[1]/i[1]");
    By fullScreenIconLocator = By.xpath("//i[@class=\"oxd-icon bi-arrows-fullscreen oxd-icon-button__icon --toggable-icon\"]");
    By reportIconLocator = By.xpath("//i[@class='oxd-icon bi-file-text-fill']");
    By searchButtonLocator = By.xpath("//button[text()=' Search ']");
    By hintsLocator = By.xpath("//div[@role='listbox']//span");

    public ReportsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openReports() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(reportsLink)).click();
    }

    public void searchReport(String hint)   {

        WebElement inputBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Type for hints...']")));
        inputBox.sendKeys(hint);

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hintsLocator));

        inputBox.sendKeys(Keys.ARROW_DOWN);
        inputBox.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchButtonLocator)).click();

    }

    public void openAndExportReport()   {
//        wait.until(ExpectedConditions.elementToBeClickable(reportIcon)).click();
//        Thread.sleep(2000);
//        wait.until(ExpectedConditions.elementToBeClickable(exportIcon)).click();
//        Thread.sleep(2000);
//        ((JavascriptExecutor) driver).executeScript("window.print();");
//        Thread.sleep(2000);

//        By reportIconLocator = By.xpath("//i[@class='oxd-icon bi-file-text-fill']");


        wait.until(ExpectedConditions.visibilityOfElementLocated(reportIconLocator));

        wait.until(ExpectedConditions.elementToBeClickable(reportIconLocator)).click();

        wait.until(ExpectedConditions.elementToBeClickable(fullScreenIconLocator)).click();

        ((JavascriptExecutor) driver).executeScript("window.print();");


    }


}










