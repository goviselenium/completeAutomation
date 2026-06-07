# Quick Start Guide - Java Selenium TestNG Framework

## 5-Minute Setup

### For Windows Users

1. **Install Prerequisites**
   - Download and install [Java 11+](https://adoptopenjdk.net/)
   - Download and install [Maven](https://maven.apache.org/download.cgi)
   - Verify: Open Command Prompt and run:
     ```
     java -version
     mvn -version
     ```

2. **Clone and Setup**
   ```powershell
   git clone <repository-url>
   cd <project-directory>
   mvn clean install
   ```

3. **Run Tests**
   ```powershell
   # All tests
   run-all-tests.bat
   
   # Smoke tests
   run-smoke-tests.bat
   
   # Regression tests
   run-regression-tests.bat
   ```

4. **View Results**
   - Open: `target/surefire-reports/index.html`
   - Logs: `logs/automation.log`

---

### For Linux/Mac Users

1. **Install Prerequisites**
   ```bash
   # Ubuntu/Debian
   sudo apt-get install openjdk-11-jdk maven
   
   # macOS with Homebrew
   brew install openjdk@11 maven
   
   # Verify
   java -version
   mvn -version
   ```

2. **Clone and Setup**
   ```bash
   git clone <repository-url>
   cd <project-directory>
   chmod +x setup.sh
   ./setup.sh
   ```

3. **Run Tests**
   ```bash
   # All tests
   ./run-all-tests.sh
   
   # Smoke tests
   ./run-smoke-tests.sh
   
   # Regression tests
   ./run-regression-tests.sh
   ```

4. **View Results**
   ```bash
   open target/surefire-reports/index.html
   cat logs/automation.log
   ```

---

## Common Commands

### Run Specific Test
```bash
# Run single test class
mvn test -Dtest=HomePageTest

# Run single test method
mvn test -Dtest=HomePageTest#testNavigateToGoogle
```

### Run with Different Environment
```bash
# QA environment
mvn test -DTEST_EXECUTION_ENV=qa

# Development environment
mvn test -DTEST_EXECUTION_ENV=dev

# CI/CD environment
mvn test -DTEST_EXECUTION_ENV=ci
```

### Run with Specific Browser
```bash
# Modify config_qa.properties: browser=firefox
mvn test -DTEST_EXECUTION_ENV=qa
```

### Run in Headless Mode
```bash
# Modify config_qa.properties: headless=true
# Or use CI config which has headless=true by default
mvn test -DTEST_EXECUTION_ENV=ci
```

---

## IDE Setup

### IntelliJ IDEA
1. Open project: `File → Open → Select project folder`
2. Maven will auto-configure
3. Right-click test class → `Run 'TestClassName'`

### Eclipse
1. Import project: `File → Import → Maven → Existing Maven Projects`
2. Select project folder
3. Right-click test class → `Run As → TestNG Test`

### VS Code
1. Install extensions: Java, TestNG, Maven
2. Open folder in VS Code
3. Maven will auto-download dependencies
4. Click on test methods to run

---

## Project Structure Overview

```
src/
├── main/java/com/testerstalk/
│   ├── pages/           ← Add new page objects here
│   ├── utils/           ← Utility classes
│   ├── models/          ← Data models
│   └── listeners/       ← TestNG listeners
├── test/
│   ├── java/com/testerstalk/tests/
│   │   ├── BaseTest.java        ← Extend for your tests
│   │   ├── HomePageTest.java    ← Example test
│   │   └── SearchResultsTest.java
│   └── resources/
│       ├── config_qa.properties ← QA configuration
│       ├── config_dev.properties
│       └── log4j2.xml
test-data/              ← Place test data files here
logs/                   ← Auto-generated test logs
```

---

## Creating Your First Test

### Step 1: Create Page Object
```java
// src/main/java/com/testerstalk/pages/LoginPage.java
package com.testerstalk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BTN = By.id("login");
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    public void login(String username, String password) {
        sendKeys(USERNAME, username);
        sendKeys(PASSWORD, password);
        click(LOGIN_BTN);
    }
    
    public boolean isLoginSuccessful() {
        return isElementDisplayed(By.id("dashboard"));
    }
}
```

### Step 2: Create Test Class
```java
// src/test/java/com/testerstalk/tests/LoginTest.java
package com.testerstalk.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest extends BaseTest {
    
    @Test(description = "Test successful login", groups = "SmokeTesting")
    public void testSuccessfulLogin() {
        driver.navigate().to("https://example.com");
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("testuser", "password123");
        
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");
    }
}
```

### Step 3: Run Test
```bash
mvn test -Dtest=LoginTest
```

---

## Debugging Tips

### Enable Verbose Output
```bash
mvn test -X
```

### Run Single Test with Output
```bash
mvn test -Dtest=HomePageTest#testNavigateToGoogle -s
```

### Check Logs
```bash
cat logs/automation.log
```

### Take Screenshots on Failure
Modify BaseTest to capture screenshots:
```java
@AfterMethod
public void tearDown() {
    if (testFailed) {
        takeScreenshot("failed_" + testName);
    }
    driver.quit();
}
```

---

## Azure DevOps Pipeline Setup

1. Create new Pipeline in Azure DevOps
2. Select this repository
3. Choose "Existing YAML file" → `azure-devops-java-pipeline.yml`
4. Save and run
5. Pipeline will:
   - Build with Maven
   - Run smoke tests
   - Run regression tests
   - Generate reports
   - Publish artifacts

---

## Troubleshooting

### "Maven command not found"
```bash
# Add Maven to PATH
# Windows: Set system environment variable M2_HOME
# Linux/Mac: brew install maven (macOS) or export PATH=$PATH:/opt/maven/bin
```

### "Java version mismatch"
```bash
# Ensure Java 11+ is installed
java -version

# Update pom.xml if needed:
<maven.compiler.source>11</maven.compiler.source>
<maven.compiler.target>11</maven.compiler.target>
```

### "WebDriver not found"
```bash
# WebDriverManager handles this automatically
# If issues persist, use config_ci.properties settings
mvn test -DTEST_EXECUTION_ENV=ci
```

### "Tests timeout"
```bash
# Increase timeout in config properties
# config_qa.properties: implicit.wait=30
```

---

## Next Steps

1. Read [JAVA_FRAMEWORK_README.md](./JAVA_FRAMEWORK_README.md) for detailed documentation
2. Review [page objects](./src/main/java/com/testerstalk/pages/) examples
3. Check [test examples](./src/test/java/com/testerstalk/tests/)
4. Explore [utilities](./src/main/java/com/testerstalk/utils/)
5. Set up your test data in the `test-data/` directory

---

## Additional Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Log4j2 Configuration](https://logging.apache.org/log4j/2.x/manual/configuration.html)

---

**Happy Testing! 🎉**

For more help, refer to JAVA_FRAMEWORK_README.md or contact Testers Talk.
