# Selenium WebDriver with TestNG Framework

A comprehensive automation testing framework using Selenium WebDriver and TestNG, converted from the original Playwright TypeScript project. This project supports both local execution and Azure DevOps Pipeline integration.

**Author:** Testers Talk  
**Version:** 1.0.0

## Table of Contents

- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
  - [Local Execution](#local-execution)
  - [Pipeline Execution](#pipeline-execution)
- [Test Organization](#test-organization)
- [Page Object Model](#page-object-model)
- [Utilities](#utilities)
- [Logging](#logging)
- [Reporting](#reporting)
- [Troubleshooting](#troubleshooting)

---

## Project Structure

```
project-root/
├── src/
│   ├── main/
│   │   └── java/com/testerstalk/
│   │       ├── pages/           # Page Object classes
│   │       │   ├── BasePage.java
│   │       │   ├── HomePage.java
│   │       │   ├── ResultPage.java
│   │       │   └── PlaylistPage.java
│   │       ├── utils/           # Utility classes
│   │       │   ├── ApiHelper.java
│   │       │   ├── ConfigManager.java
│   │       │   ├── CsvHelper.java
│   │       │   ├── ExcelHelper.java
│   │       │   └── JsonHelper.java
│   │       ├── models/          # Data models
│   │       │   ├── TestData.java
│   │       │   └── TestResult.java
│   │       └── listeners/       # Test listeners (optional)
│   └── test/
│       ├── java/com/testerstalk/tests/
│       │   ├── BaseTest.java
│       │   ├── HomePageTest.java
│       │   └── SearchResultsTest.java
│       └── resources/
│           ├── config_qa.properties
│           ├── config_dev.properties
│           ├── config_ci.properties
│           └── log4j2.xml
├── test-data/
│   ├── api_requests/
│   ├── dev/
│   ├── qa/
│   └── automation_test_data.yaml
├── logs/                        # Test execution logs
├── target/                      # Maven build output
├── pom.xml                      # Maven dependencies
├── testng.xml                   # Main TestNG suite
├── testng-smoke.xml             # Smoke tests suite
├── testng-regression.xml        # Regression tests suite
├── azure-devops-java-pipeline.yml  # CI/CD Pipeline
├── run-all-tests.bat            # Run all tests (Windows)
├── run-smoke-tests.bat          # Run smoke tests (Windows)
├── run-regression-tests.bat     # Run regression tests (Windows)
├── run-all-tests.sh             # Run all tests (Linux/Mac)
├── run-smoke-tests.sh           # Run smoke tests (Linux/Mac)
├── run-regression-tests.sh      # Run regression tests (Linux/Mac)
└── setup.sh                     # Project setup script
```

---

## Prerequisites

### System Requirements
- **Java:** JDK 11 or higher
- **Maven:** 3.6.0 or higher
- **Git:** For version control
- **Browser:** Chrome or Firefox (WebDriver will be auto-downloaded)

### Installation

#### Windows

1. **Install Java 11+**
   ```powershell
   # Check if Java is installed
   java -version
   ```

2. **Install Maven**
   ```powershell
   # Using Chocolatey
   choco install maven
   
   # Verify installation
   mvn -version
   ```

3. **Clone the repository**
   ```powershell
   git clone <repository-url>
   cd <project-directory>
   ```

#### Linux/Mac

```bash
# Install Java (Ubuntu/Debian)
sudo apt-get update
sudo apt-get install openjdk-11-jdk

# Install Maven (Ubuntu/Debian)
sudo apt-get install maven

# Verify installations
java -version
mvn -version

# Clone repository
git clone <repository-url>
cd <project-directory>
```

---

## Installation & Setup

### 1. Download Dependencies

```bash
# Windows
mvn clean install

# Linux/Mac
mvn clean install
```

### 2. Setup Script (Linux/Mac)

```bash
chmod +x setup.sh
./setup.sh
```

### 3. Verify Setup

```bash
mvn test --version
```

---

## Configuration

### Environment-Specific Properties

Configuration files are located in `src/test/resources/`:

- **config_qa.properties** - QA environment (default, headless=false)
- **config_dev.properties** - Development environment
- **config_ci.properties** - CI/CD Pipeline environment (headless=true)

### key Configuration Parameters

```properties
# Browser Configuration
browser=chrome                  # Options: chrome, firefox
headless=false                 # Run in headless mode
implicit.wait=10               # Implicit wait in seconds

# Application URLs
google.url=https://www.google.com

# Logging
log.level=INFO
log.file=logs/automation.log
```

### Switching Environments

```powershell
# Set environment variable before running tests
Set-Item -Path Env:TEST_EXECUTION_ENV -Value "qa"
mvn test

# Or pass as Maven argument
mvn test -DTEST_EXECUTION_ENV=qa
```

---

## Running Tests

### Local Execution

#### Running All Tests (Windows)

```powershell
run-all-tests.bat
```

#### Running Smoke Tests (Windows)

```powershell
run-smoke-tests.bat
```

#### Running Regression Tests (Windows)

```powershell
run-regression-tests.bat
```

#### Running All Tests (Linux/Mac)

```bash
./run-all-tests.sh
```

#### Running Specific Test Class

```bash
mvn test -Dtest=HomePageTest

# Run specific test method
mvn test -Dtest=HomePageTest#testNavigateToGoogle
```

#### Running with Specific Groups

```bash
# Run only smoke tests
mvn test -Dgroups="SmokeTesting"

# Run only regression tests
mvn test -Dgroups="RegressionTesting"

# Run multiple groups
mvn test -Dgroups="SmokeTesting|RegressionTesting"
```

#### Running with TestNG Suite Files

```bash
# Run main suite
mvn test -Dsuite=testng.xml

# Run smoke suite
mvn test -Dsuite=testng-smoke.xml

# Run regression suite
mvn test -Dsuite=testng-regression.xml
```

### Pipeline Execution

#### Azure DevOps

The project includes the `azure-devops-java-pipeline.yml` file for CI/CD integration.

**Prerequisites:**
1. Push code to a Git repository (GitHub, Azure Repos, etc.)
2. Create an Azure DevOps project
3. Connect your Git repository

**Setup Steps:**

1. In Azure DevOps, go to **Pipelines** → **New Pipeline**
2. Select your repository
3. Choose **Existing Azure Pipelines YAML file**
4. Select `azure-devops-java-pipeline.yml`
5. Save and run

**Pipeline Features:**
- Automated builds on commit to main branch
- Scheduled daily runs (2:30 AM UTC)
- Parallel test execution
- Smoke and Regression test stages
- HTML reports and artifacts
- Email notifications

---

## Test Organization

### Test Groups

Tests are organized using TestNG groups:

```java
@Test(groups = {"SmokeTesting"})
public void testSearchWithKeywords(String keyword) {
    // Test code
}

@Test(groups = {"RegressionTesting"})
public void testNumberOfSearchResults() {
    // Test code
}
```

### Test Tagging and Filtering

```bash
# Run smoke tests
mvn test -Dgroups="SmokeTesting"

# Run regression tests only
mvn test -Dgroups="RegressionTesting"
```

---

## Page Object Model

The framework uses the Page Object Model pattern for maintainability.

### BasePage Class

All page objects extend `BasePage` which provides:

```java
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    // Common methods
    protected void navigateTo(String url)
    protected WebElement waitForElementVisible(By locator)
    protected void click(By locator)
    protected void sendKeys(By locator, String text)
    protected String getText(By locator)
    protected String getAttribute(By locator, String attributeName)
    protected boolean isElementDisplayed(By locator)
    protected void takeScreenshot(String fileName)
}
```

### Example Page Object

```java
public class HomePage extends BasePage {
    private static final By SEARCH_TEXTBOX = By.id("APjFqb");
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    public void searchWithKeywords(String keyword) {
        click(SEARCH_TEXTBOX);
        sendKeys(SEARCH_TEXTBOX, keyword);
        driver.findElement(SEARCH_TEXTBOX).submit();
    }
}
```

### Using Page Objects in Tests

```java
public class HomePageTest extends BaseTest {
    @Test
    public void testSearch() {
        homePage.goToURL("https://www.google.com");
        homePage.searchWithKeywords("Selenium");
        Assert.assertTrue(resultPage.areResultsDisplayed());
    }
}
```

---

## Utilities

### JsonHelper

```java
// Load JSON as Map
Map<String, Object> data = JsonHelper.loadJsonAsMap("path/to/file.json");

// Load JSON as POJO
TestData testData = JsonHelper.loadJsonAsObject("path/to/file.json", TestData.class);

// Write object to JSON
JsonHelper.writeObjectToJson("path/to/output.json", myObject);
```

### CsvHelper

```java
// Read CSV file
List<Map<String, String>> records = CsvHelper.readCsvFile("path/to/file.csv");

// Get specific row
Map<String, String> row = CsvHelper.getCsvRow("path/to/file.csv", 0);
```

### ExcelHelper

```java
// Read Excel file
List<Map<String, String>> records = ExcelHelper.readExcelFile("path/to/file.xlsx", "Sheet1");

// Get specific row
Map<String, String> row = ExcelHelper.getExcelRow("path/to/file.xlsx", "Sheet1", 0);
```

### ApiHelper

```java
// Make API calls
Response response = ApiHelper.getRequest("/endpoint", "https://api.example.com");
Response response = ApiHelper.postRequest("/endpoint", "https://api.example.com", requestBody);
int statusCode = response.getStatusCode();
String body = response.getBody().asString();
```

### ConfigManager

```java
// Get configuration values
String browserType = ConfigManager.getProperty("browser", "chrome");
int timeout = ConfigManager.getIntProperty("implicit.wait", 10);
boolean headless = ConfigManager.getBooleanProperty("headless", false);
```

---

## Logging

The framework uses Log4j2 for logging. Configuration is in `src/test/resources/log4j2.xml`.

```java
private static final Logger logger = LogManager.getLogger(YourClass.class);

logger.info("Test information");
logger.warn("Test warning");
logger.error("Test error", exception);
logger.debug("Debug information");
```

Logs are saved to:
- **Console:** Real-time output
- **File:** `logs/automation.log`

---

## Reporting

### TestNG HTML Reports

Located in the `test-output` directory after test execution.

### Maven Surefire Reports

```
target/surefire-reports/
```

### Accessing Reports

```bash
# After test execution
# Windows
start target\surefire-reports\index.html

# Linux/Mac
open target/surefire-reports/index.html
```

### JUnit XML Report

The `pom.xml` is configured to generate JUnit XML reports for CI/CD integration.

---

## Troubleshooting

### Common Issues

#### 1. Java Not Found
```
Solution: Ensure Java 11+ is installed and JAVA_HOME is set
java -version
```

#### 2. Maven Not Found
```
Solution: Install Maven and add to system PATH
mvn -version
```

#### 3. WebDriver Issues
```
Solution: WebDriverManager automatically handles driver downloads
If issues persist, check browser compatibility:
- Chrome/Chromium for ChromeDriver
- Firefox for GeckoDriver
```

#### 4. Tests Fail Due to Timeouts
```
Solution: Adjust timeout values in config properties
implicit.wait=15  # Increase from 10 to 15 seconds
```

#### 5. Port Already in Use
```
Solution: Kill the process using the port or use different port
```

### Debug Mode

Run tests with debug output:

```bash
mvn test -X  # Detailed Maven debug output
mvn test -Dlog4j.configurationFile=log4j2-debug.xml
```

---

## CI/CD Integration

### GitHub Actions

```yaml
name: Java Selenium Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '11'
      - run: mvn clean test
```

### Jenkins

```groovy
pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean install'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
    }
    post {
        always {
            junit 'target/surefire-reports/**/*.xml'
        }
    }
}
```

---

## Best Practices

1. **Use Page Object Model** - Encapsulate element locators
2. **Explicit Waits** - Use wait mechanisms instead of sleep()
3. **Logging** - Add meaningful log messages for debugging
4. **Data-Driven Testing** - Use test data files
5. **Group Tests** - Organize with @Test groups
6. **Exception Handling** - Handle exceptions gracefully
7. **Configuration Management** - Externalize configuration
8. **Screenshot on Failure** - Capture visual evidence
9. **Assertions** - Use meaningful assertions
10. **Code Comments** - Document complex test logic

---

## Contributing

1. Create feature branch: `git checkout -b feature/new-feature`
2. Commit changes: `git commit -m 'Add new feature'`
3. Push to branch: `git push origin feature/new-feature`
4. Submit pull request

---

## Support

For issues, questions, or contributions:
- Create an issue on the repository
- Contact the Testers Talk team

---

## License

This project is licensed under the ISC License.

---

## Changelog

### Version 1.0.0 (Initial Release)
- Converted from Playwright TypeScript to Selenium Java/TestNG
- Added Maven build configuration
- Implemented Page Object Model
- Created comprehensive utilities
- Added Azure DevOps CI/CD pipeline
- Included local execution scripts
- Full logging and reporting setup

---

**Last Updated:** 2026-03-30  
**Author:** Testers Talk
