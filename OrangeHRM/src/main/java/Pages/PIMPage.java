package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class PIMPage
{
    protected WebDriver driver;
    protected WebDriverWait wait;


    private final By addEmployeeBtn = By.xpath("//button[contains(.,'Add')]");
    private final By firstName = By.name("firstName");
    private final By lastName = By.name("lastName");
    private final By employeeId = By.xpath("//label[text()='Employee Id']/../following-sibling::div//input");
    private final By toggleCreateLogin = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span");
    private final By username = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    private final By password = By.xpath("//label[text()='Password']/../following-sibling::div//input");
    private final By confirmPassword = By.xpath("//label[text()='Confirm Password']/../following-sibling::div//input");
    private final By saveBtn = By.xpath("//button[@type='submit']");


    private final By photographUpload = By.xpath("//input[@type='file']");



    public PIMPage(WebDriver driver ) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addEmployee(String fName, String lName, String empID, String uname, String pass) {

            wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fName);
            driver.findElement(lastName).sendKeys(lName);
            driver.findElement(employeeId).clear();
            driver.findElement(employeeId).sendKeys(empID);


        WebElement uploadInput = wait.until(ExpectedConditions.presenceOfElementLocated(photographUpload));
        uploadInput.sendKeys("D:\\Selenium\\OIP.jpeg");


        wait.until(ExpectedConditions.elementToBeClickable(toggleCreateLogin)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(uname);
            wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
            wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword)).sendKeys(pass);
            wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();

    }


    private final By toastSuccessMessage = By.xpath("//*[@id=\"oxd-toaster_1\"]/div");
    public void assertEmployeeAddedSuccessfully() {
        WebElement toast = wait.until(ExpectedConditions.visibilityOfElementLocated(toastSuccessMessage));
        Assert.assertTrue(toast.isDisplayed(), "Success message not displayed after adding employee.");
    }


    public boolean isFieldValidationDisplayed(String fieldName) {
        String xpath = "";
        switch (fieldName.toLowerCase()) {
            case "firstname":
                xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[1]/span";
                break;
            case "lastname":
                xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[3]/span";
                break;
            case "username":
                xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[1]/div/span";
                break;
            case "password":
                xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/span";
                break;
            default:
                System.out.println("Invalid field name: " + fieldName);
                return false;
        }

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            return error.isDisplayed() && error.getText().equals("Required");
        } catch (Exception e) {
            System.out.println("Error not found for " + fieldName + ": " + e.getMessage());
            return false;
        }
    }




}




