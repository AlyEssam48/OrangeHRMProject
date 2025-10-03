package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class AdminPage
{
    protected WebDriver driver;
    protected WebDriverWait wait;
    private final By addBtn = By.xpath("//button[contains(.,'Add')]");
    private final By userRoleSelect = By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");
    private final By roleOptionTemplate = By.xpath("//div[@role='listbox']//span[text()='%s']");
    private final By employeeNameField = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
    private final By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private final By statusSelect = By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]");
    private final By statusOptionEnabled = By.xpath("//div[@role='listbox']//span[text()='Enabled']");
    private final By passwordField = By.xpath("//label[text()='Password']/../following-sibling::div//input");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../following-sibling::div//input");
    private final By saveBtn = By.xpath("//button[@type='submit']");
    private final By toasSuccessMessage = By.xpath("//*[@id=\"oxd-toaster_1\"]/div");



    public AdminPage(WebDriver driver)

    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void addUserAndAssignRole(String employeeName, String usernameToCreate, String role, String password)   {

        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();

        wait.until(ExpectedConditions.elementToBeClickable(userRoleSelect)).click();

        driver.findElement(By.xpath(String.format("//div[@role='listbox']//span[text()='%s']", role))).click();


//        driver.findElement(employeeNameField).sendKeys(employeeName);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']")));
//        Thread.sleep(5000);
//        driver.findElement(employeeNameField).sendKeys(Keys.ARROW_DOWN);
//        driver.findElement(employeeNameField).sendKeys(Keys.ENTER);
//

            WebElement empInput = wait.until(ExpectedConditions.elementToBeClickable(employeeNameField));
            empInput.clear();
            empInput.sendKeys(employeeName.substring(0, 3));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listbox']//span")));
            empInput.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

        driver.findElement(usernameField).sendKeys(usernameToCreate);

        driver.findElement(statusSelect).click();
        wait.until(ExpectedConditions.elementToBeClickable(statusOptionEnabled)).click();

        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(password);

        driver.findElement(saveBtn).click();

    }



    public void assertEmployeeRoleSuccessfully() {
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(toasSuccessMessage));
        Assert.assertTrue(toast.isDisplayed(), "Success message not displayed after adding employee.");
    }



}
