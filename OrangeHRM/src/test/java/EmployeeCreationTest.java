import DataProviders.DataProviders;
import Pages.AdminPage;
import Pages.DashboardPage;
import Pages.LoginPage;
import Pages.PIMPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;
public class EmployeeCreationTest extends BaseTest {

    @Test(priority = 0, dataProvider = "CSVInvalidLoginData" , dataProviderClass = DataProviders.class)
     public void InvalidLogin(String ussernam, String Pass)
    {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ussernam, Pass);
        loginPage.assertOnErrorMessage();
    }



    @Test(priority = 1, dataProvider = "excelinvalidEmployee", dataProviderClass = DataProviders.class)
    public void testNegativeAddEmployee(String firstName, String lastName, String empId, String username,
                    String password, String expectedErrorField, String UseLOgin, String PassLogin) {

        LoginPage login = new LoginPage(driver);
        login.login( UseLOgin,PassLogin);
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.goToPIM();
        PIMPage pim = new PIMPage(driver);
        pim.addEmployee(firstName, lastName, empId, username, password);
        boolean isErrorShown = pim.isFieldValidationDisplayed(expectedErrorField);

        if (isErrorShown) {
            ScreenshotUtil.takeScreenshot(driver, "ValidationError_" + expectedErrorField);
        }
        Assert.assertTrue(isErrorShown, "Validation error was NOT shown for: " + expectedErrorField);
        dashboard.logout();
    }





    @Test(priority = 2, dataProvider = "excelEmployeeCreationAndRoleAssignment" , dataProviderClass = DataProviders.class)   // test InvalidLogin
    public void testEmployeeCreationAndRoleAssignment(String uname ,String Pass,String fname , String Lname ,
                              String emID , String UnameCreat , String Ename, String Uscreat ,String role) throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login(uname, Pass);
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.goToPIM();
        PIMPage pim = new PIMPage(driver);
        pim.addEmployee(fname,Lname, emID,UnameCreat,Pass);
        pim.assertEmployeeAddedSuccessfully();
        dashboard.goToAdmin();
        AdminPage admin = new AdminPage(driver);
        admin.addUserAndAssignRole(Ename,Uscreat,role,Pass);
        admin.assertEmployeeRoleSuccessfully();
        dashboard.logout();
        login.login(Uscreat,Pass);
        dashboard.logout();

    }






}
