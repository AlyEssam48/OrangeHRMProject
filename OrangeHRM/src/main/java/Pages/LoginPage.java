package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage  {

    protected WebDriver driver;
    protected WebDriverWait wait;


    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p");

    public LoginPage(WebDriver driver ) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

//    public void assertOnErrorMessage() {
//        WebElement errorMsg = driver.findElement(errorMessage);
//        String actualErrorText = errorMsg.getText();
//        Assert.assertTrue(actualErrorText.contains("Invalid credentials"));
//    }

    public void assertOnErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-alert-content-text"))
        ).getText();

        Assert.assertEquals(actualMessage.trim(), "Invalid credentials", "Login error message mismatch");
    }





}
