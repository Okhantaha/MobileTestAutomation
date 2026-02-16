# 🚀 Mobile Test Automation Framework

Professional Appium-based mobile test automation framework using Java, TestNG, and Page Object Model design pattern.

## ✨ Key Features

- **Page Object Model (POM)** design pattern for maintainable test code
- **Extent Reports** for beautiful HTML test reporting with screenshots
- **Dynamic Wait Strategies** (WebDriverWait, Fluent Wait) - no Thread.sleep!
- **JSON Data-Driven Testing** with 10+ test user configurations
- **Screenshot capture** on test pass/fail and page transitions
- **Config file management** with properties file
- **Multiple test suites** with organized test classes
- **WaitHelper utility** for smart element waits
- **18 automated test scenarios** covering all app functionality

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 17 | Programming language |
| **Appium** | 7.6.0 | Mobile automation framework |
| **Selenium** | 3.141.59 | WebDriver API |
| **TestNG** | 7.7.1 | Test framework |
| **Extent Reports** | 5.0.9 | HTML reporting |
| **Gson** | 2.10.1 | JSON parsing |
| **Maven** | 3.6+ | Build tool |

## 📂 Project Structure
```
MobileTestAutomation/
├── src/test/
│   ├── java/
│   │   ├── base/
│   │   │   └── BaseTest.java                 # Base test setup/teardown
│   │   ├── pages/
│   │   │   ├── LoginPage.java                # Login page objects
│   │   │   └── DashboardPage.java            # Dashboard page objects
│   │   ├── tests/
│   │   │   ├── LoginTest.java                # 6 login test scenarios
│   │   │   ├── DashboardTest.java            # 5 dashboard test scenarios
│   │   │   └── JsonTest.java                 # 7 JSON data-driven tests
│   │   └── utils/
│   │       ├── ConfigReader.java             # Properties file reader
│   │       ├── ExtentReportManager.java      # Report configuration
│   │       ├── ScreenshotHelper.java         # Screenshot utilities
│   │       ├── WaitHelper.java               # Dynamic wait strategies
│   │       ├── JsonDataReader.java           # JSON data loader
│   │       └── User.java                     # User model class
│   └── resources/
│       ├── config.properties                  # Configuration file
│       └── users.json                         # Test data (10 users)
├── test-output/                               # Generated test reports
│   ├── TestReport_[timestamp].html            # Extent HTML report
│   └── screenshots/                           # Test screenshots
├── pom.xml                                    # Maven dependencies
├── testng.xml                                 # TestNG suite configuration
└── README.md
```

## ⚙️ Prerequisites

Before running tests, ensure you have:

- **Java JDK 17+** installed
- **Node.js** (for Appium)
- **Appium Server** (`npm install -g appium`)
- **Android SDK** with platform tools
- **Maven 3.6+**
- **Android Emulator** or physical device
- **APK file** (from [TestApp repository](https://github.com/Okhantaha/TestApp))

## 🔧 Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/Okhantaha/MobileTestAutomation.git
cd MobileTestAutomation
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Configure Test Settings
Edit `src/test/resources/config.properties`:
```properties
# Appium Server
appium.url=http://127.0.0.1:4723

# Device Configuration
device.name=emulator-5554
platform.name=Android

# App Configuration
app.path=app-debug.apk

# Timeouts
implicit.wait=10
default.timeout=10
```

### 4. Place APK File
Download APK from [TestApp releases](https://github.com/Okhantaha/TestApp) and place in project root:
```
MobileTestAutomation/
└── app-debug.apk
```

### 5. Start Android Emulator
```bash
# List available emulators
emulator -list-avds

# Start emulator
emulator -avd YOUR_AVD_NAME
```

### 6. Start Appium Server
```bash
appium
```

## 🧪 Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=DashboardTest
mvn test -Dtest=JsonTest
```

### Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run from IDE (IntelliJ IDEA)
1. Right-click on test class
2. Select **Run 'TestClassName'**
3. Or run entire test suite via `testng.xml`

## 📊 Test Reports

After test execution:

### Extent HTML Report
- Location: `test-output/TestReport_[timestamp].html`
- Features:
  - Test pass/fail status with color coding
  - Step-by-step test execution logs
  - Embedded screenshots for each test
  - Execution time and system info
  - Beautiful, responsive UI

### Screenshots
- Location: `test-output/screenshots/`
- Captured on:
  - Test failure (error screen)
  - Test success (final screen)
  - Page transitions (manual capture)

### Console Output
- Real-time test execution logs
- TestNG summary (Passes/Failures/Skips)

## 🧪 Test Coverage

### LoginTest (6 Tests)
| Test | Description | Expected Result |
|------|-------------|-----------------|
| testSuccessfulLogin | Valid TC and password | Dashboard opens |
| testEmptyFields | No input | Error: "Fill all fields" |
| testInvalidTC | TC too short (123) | Error: "TC must be 11 digits" |
| testWrongPassword | Invalid password | Error: "Invalid credentials" |
| testForgotPasswordLink | Click forgot password | Password reset message |
| testRememberMeCheckbox | Remember me checked | Dashboard opens |

### DashboardTest (5 Tests)
| Test | Description | Expected Result |
|------|-------------|-----------------|
| testLoginToDashboard | Login → Dashboard | Welcome message displays |
| testDashboardUserInfo | User TC display | Correct TC shown |
| testProfileButton | Profile button click | Profile message displays |
| testSettingsButton | Settings button click | Settings message displays |
| testLogout | Logout button | Returns to Login screen |

### JsonTest (7 Tests)
| Test | User | TC | Expected |
|------|------|----|----|
| testValidUserFromJson | valid | 12345678901 | Success |
| testInvalidTCFromJson | invalid_tc_short | 123 | Fail |
| testInvalidPasswordFromJson | invalid_password | wrongpassword | Fail |
| testUser1FromJson | user1 | 11111111111 | Success |
| testListAllUsers | - | - | Lists all 10 users |
| testUser2FromJson | user2 | 22222222222 | Success |
| testUser3FromJson | user3 | 33333333333 | Success |

**Total: 18 Automated Test Scenarios** ✅

## 🗂️ Test Data Management

### Config File (`config.properties`)
Centralized configuration for easy maintenance:
```properties
appium.url=http://127.0.0.1:4723
device.name=emulator-5554
platform.name=Android
app.path=app-debug.apk
valid.tc=12345678901
valid.password=111111
```

### JSON Test Data (`users.json`)
Data-driven testing with multiple user profiles:
```json
{
  "users": [
    {
      "id": "valid",
      "tc": "12345678901",
      "password": "111111",
      "expected": "Success",
      "description": "Valid test user"
    },
    {
      "id": "invalid_tc_short",
      "tc": "123",
      "password": "111111",
      "expected": "Fail",
      "description": "TC too short"
    }
  ]
}
```

## 🏗️ Framework Architecture

### Page Object Model
Separates page elements and actions from test logic:
```java
// LoginPage.java - Page Objects
public class LoginPage {
    private By tcField = By.id("com.personal.testapp:id/tcField");
    private By loginButton = By.id("com.personal.testapp:id/loginButton");
    
    public void login(String tc, String password) {
        driver.findElement(tcField).sendKeys(tc);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}

// LoginTest.java - Test Logic
@Test
public void testSuccessfulLogin() {
    loginPage.login("12345678901", "111111");
    Assert.assertTrue(dashboardPage.isDashboardDisplayed());
}
```

### Dynamic Wait Strategy
Smart waits instead of Thread.sleep:
```java
// WaitHelper.java
public void waitForDashboard() {
    WebDriverWait wait = new WebDriverWait(driver, 10);
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.id("com.personal.testapp:id/welcomeText")
    ));
}
```

### Extent Reports Integration
Detailed HTML reports with screenshots:
```java
@AfterMethod
public void tearDown(ITestResult result) {
    if (result.getStatus() == ITestResult.SUCCESS) {
        test.pass("Test PASSED: " + result.getName());
        String screenshot = captureBase64Screenshot(driver);
        test.pass("Screenshot:", MediaEntityBuilder
            .createScreenCaptureFromBase64String(screenshot).build());
    }
}
```

## 🎓 Best Practices Implemented

✅ **No hardcoded waits** - Using WebDriverWait and FluentWait  
✅ **Centralized configuration** - Properties file for easy updates  
✅ **Data-driven testing** - JSON file for test data  
✅ **Detailed reporting** - Extent Reports with screenshots  
✅ **Clean code** - Page Object Model pattern  
✅ **Reusable utilities** - WaitHelper, ScreenshotHelper, ConfigReader  
✅ **Test independence** - Each test can run standalone  
✅ **Proper assertions** - Using TestNG assertions  

## 🔄 CI/CD Ready

This framework can be integrated with:
- **GitHub Actions** for automated test runs
- **Jenkins** for continuous testing
- **Docker** for containerized test execution

## 🐛 Troubleshooting

### Appium Connection Issues
```bash
# Check Appium server is running
curl http://127.0.0.1:4723/status

# Restart Appium
pkill -f appium
appium
```

### Device Not Found
```bash
# List connected devices
adb devices

# Start emulator
emulator -avd YOUR_AVD_NAME
```

### APK Installation Failed
```bash
# Uninstall old version
adb uninstall com.personal.testapp

# Reinstall
adb install app-debug.apk
```

## 📚 Documentation

- [Appium Documentation](http://appium.io/docs/en/latest/)
- [TestNG Documentation](https://testng.org/doc/)
- [Extent Reports Documentation](https://www.extentreports.com/docs/versions/5/java/index.html)

## 🤝 Contributing

This is a personal learning project, but suggestions are welcome!

## 📄 License

This project is created for educational and practice purposes.

## 👤 Author

**Okhan Taha**
- GitHub: [@Okhantaha](https://github.com/Okhantaha)
- Test Application: [TestApp](https://github.com/Okhantaha/TestApp)

## 🔗 Related Projects

- [TestApp](https://github.com/Okhantaha/TestApp) - Android application being tested by this framework

---

**Built with ❤️ for learning mobile test automation**

