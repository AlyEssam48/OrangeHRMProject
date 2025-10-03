package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private final By userProfileDropdown = By.xpath("//p[@class='oxd-userdropdown-name']");
    private final By logoutButton = By.xpath("//a[text()='Logout']");
    private final By pimMenu = By.xpath("//a[contains(.,'PIM')]");
    private final By adminMenu = By.xpath("//a[contains(.,'Admin')]");
    private final By reportsMenu = By.xpath("//a[contains(.,'Reports') or contains(.,'Performance')]");


    public DashboardPage(WebDriver driver)

       {
        this.driver = driver;
           this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

    public void goToPIM()
    {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();

    }
    public void goToAdmin() {wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userProfileDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }


//    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='oxd-userdropdown-name']"))).click();w
//ait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Logout']"))).click();




    public void goToReports()
    {
        wait.until(ExpectedConditions.elementToBeClickable(reportsMenu)).click();
    }




}
