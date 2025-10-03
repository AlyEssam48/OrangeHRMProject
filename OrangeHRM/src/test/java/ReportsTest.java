import DataProviders.DataProviders;
import Pages.DashboardPage;
import Pages.ReportsPage;
import org.testng.annotations.Test;
import Pages.LoginPage;


public class ReportsTest extends BaseTest {

    @Test(dataProvider = "ExcelReportSearch", dataProviderClass = DataProviders.class )
    public void testReport(String username, String password, String searchTerm) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
 DashboardPage dashboardPage = new DashboardPage(driver);
        loginPage.login(username, password);
        ReportsPage reportsPage = new ReportsPage(driver);
        reportsPage.openReports();
        reportsPage.searchReport(searchTerm);
        reportsPage.openAndExportReport();
       dashboardPage.logout();

    }


}



//    @Test
//    public void testReports() throws InterruptedException {
//        LoginPage loginPage = new LoginPage(driver);
//        loginPage.login("Admin", "admin123");
//
//        ReportsPage reportsPage = new ReportsPage(driver);
//        reportsPage.openReports();
//        reportsPage.searchReport("E");
//        reportsPage.openAndExportReport();
//
//    }





