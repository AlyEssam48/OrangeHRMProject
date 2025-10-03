# OrangeHRM Automation Framework

## 📌 Overview

OrangeHRM is a Java-based Selenium Test Automation Framework designed specifically for testing the OrangeHRM application.
The framework follows the Page Object Model (POM) pattern, supports data-driven testing using Excel/CSV/DataProviders,
and generates professional test reports using Allure.

---

## Installation and Prerequisites

Before running the automation tests, make sure you have the following software installed:

### Prerequisites:

- **Java (JDK 21)** - [Download here](https://download.oracle.com/java/21/latest/jdk-21_windows-x64_bin.exe)
- **Maven** - [Download here](https://dlcdn.apache.org/maven/maven-3/3.9.11/binaries/apache-maven-3.9.11-bin.zip)
- **Allure Framework** - [Installation Guide](https://allurereport.org/docs/)
- Selenium WebDriver
- TestNG - Integrated via Maven dependency
- Apache POI – Excel file handling
- Custom CSV utility – CSV-based data handling

---

## Technologies Used

1. Selenium: For web automation, controlling the browser during tests.
2. TestNG: For test management and execution.
3. Allure: For generating beautiful, interactive test reports.
4. Java: Programming language used to write test scripts.
5. Apache Commons CSV: For handling CSV file operations.
6. Apache POI: For reading and writing Excel files.

---

## 📂 Project Structure
```bash

OrangeHRM/
├── pom.xml # Maven dependencies & build config
├── testng.xml # TestNG suite configuration
├── src/
│ ├── main/java/Pages/ # Page Object classes
│ │ ├── LoginPage.java # Handles login functionality
│ │ ├── DashboardPage.java # Dashboard page actions
│ │ ├── AdminPage.java # Admin-related functionality
│ │ ├── PIMPage.java # PIM module actions
│ │ └── ReportsPage.java # Reports management actions
│ │
│ ├── test/java/ # Test cases & utilities
│ │ ├── BaseTest.java # Base test setup (driver, config, teardown)
│ │ ├── EmployeeCreationTest.java# Positive test case (employee creation, role assignment)
│ │ ├── ReportsTest.java # Report generation/validation tests
│ │ ├── ScreenshotUtil.java # Screenshot capture utility
│ │ │
│ │ ├── DataProviders/ # Test data providers
│ │ │ └── DataProviders.java # Centralized data provider logic
│ │ │
│ │ ├── utils/ # Helper utilities
│ │ │ ├── ConfigLoader.java # Loads config.properties
│ │ │ ├── CSVFileManager.java # CSV-based data handling
│ │ │ └── ExcelFileManager.java# Excel-based data handling
│ │
│ └── test/resources/ # Config & test data
│ ├── config.properties # Project configuration (URL, credentials, etc.)
│ ├── testdata.csv # CSV-based test data
│ └── testdata.xlsx # Excel-based test data
│
├── allure-report/ # Generated test execution reports
└── .idea/ # IntelliJ project settings
```

## 🧪 Automated Test Cases

| **ID** | **Test Case**                 | **Description**                                                                    | **Data Source**                 |
| ------ | ----------------------------- | ---------------------------------------------------------------------------------- | ------------------------------- |
| TC-01  | Login – Valid Credentials     | Verify user can login with valid username & password.                              | config.properties             |
| TC-02  | Login – Invalid Credentials   | Verify system shows error message for invalid login.                               | testdata.csv, testdata.xlsx |
| TC-03  | Employee Creation             | Add a new employee and validate successful creation.                               | testdata.xlsx                 |
| TC-04  | Employee Role Assignment      | Assign roles to the newly created employee.                                        | testdata.xlsx                 |
| TC-05  | PIM Module – Employee Records | Validate employee list search and update functionality.                            | testdata.csv                  |
| TC-06  | Reports – Generate Report     | Verify user can generate HR reports.                                               | testdata.xlsx                 |
| TC-07  | Reports – Invalid Filters     | Validate error handling with invalid filter combinations.                          | testdata.csv                  |
| TC-08  | Negative Scenarios            | Validate edge cases such as empty fields, invalid inputs, and access restrictions. | testdata.csv                  |

---

## How to Run Tests

1. Clone the repository

```bash

git clone <https://github.com/AlyEssam48/OrangeHRMProject.git>
cd OrangeHRM

```
2-Run tests with Maven

```bash
mvn clean test
```
---

3-Generate Allure Report
```bash

allure generate --clean
allure serve -h localhost
```

👉 This will automatically open the report in your browser.
---

📸 Screenshots
Failed tests will automatically capture screenshots and store them in:

/screenshots/
