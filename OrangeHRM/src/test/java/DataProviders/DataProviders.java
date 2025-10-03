package DataProviders;

import org.testng.annotations.DataProvider;
import utils.CSVFileManager;
import utils.ExcelFileManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DataProviders {

    @DataProvider(name = "excelEmployeeCreationAndRoleAssignment")
    public Object[][] getRegisterData() {
        ExcelFileManager excelFileManager = new ExcelFileManager("src/test/resources/testdata.xlsx", "Sheet3");
        return excelFileManager.addDataToTwoDArray();
    }



    @DataProvider(name = "CSVInvalidLoginData")
    public Object[][] getCSVLoginData() {
        CSVFileManager csv = new CSVFileManager("src/test/resources/testdata.csv");
        List<String[]> rows = csv.getRows();
        Object[][] data = new Object[rows.size()][2];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i)[0];
            data[i][1] = rows.get(i)[1];
        }
        return data;
    }



    @DataProvider(name = "excelinvalidEmployee")
    public Object[][] getEmployeeData() {
        ExcelFileManager excelFileManager = new ExcelFileManager("src/test/resources/testdata.xlsx", "Sheet2");
        return excelFileManager.addDataToTwoDArray();
    }


    @DataProvider(name = "ExcelReportSearch")
    public Object[][] getReportData() {
        ExcelFileManager excelFileManager = new ExcelFileManager("src/test/resources/testdata.xlsx", "Sheet4");
        return excelFileManager.addDataToTwoDArray();
    }



}
