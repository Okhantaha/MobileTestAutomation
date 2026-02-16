package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.ExtentReportManager;
import utils.ScreenshotHelper;
import utils.WaitHelper;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    protected AndroidDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    protected WaitHelper waitHelper;

    @BeforeSuite
    public void setupSuite() {
        extent = ExtentReportManager.createInstance();
    }

    @BeforeMethod
    public void setup() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", ConfigReader.getPlatformName());
        caps.setCapability("automationName", ConfigReader.getAutomationName());
        caps.setCapability("deviceName", ConfigReader.getDeviceName());
        caps.setCapability("app", ConfigReader.getAppPath());
        caps.setCapability("noReset", ConfigReader.getNoReset());
        caps.setCapability("fullReset", ConfigReader.getFullReset());

        driver = new AndroidDriver(new URL(ConfigReader.getAppiumUrl()), caps);
        driver.manage().timeouts().implicitlyWait(ConfigReader.getImplicitWait(), TimeUnit.SECONDS);

        waitHelper = new WaitHelper(driver);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try {
                if (result.getStatus() == ITestResult.FAILURE) {
                    test.fail("Test BAŞARISIZ: " + result.getName());
                    test.fail(result.getThrowable());

                    String base64Screenshot = ScreenshotHelper.captureBase64Screenshot(driver);
                    test.fail("Hata Ekranı:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

                } else if (result.getStatus() == ITestResult.SUCCESS) {
                    test.pass("Test BAŞARILI: " + result.getName());

                    String base64Screenshot = ScreenshotHelper.captureBase64Screenshot(driver);
                    test.pass("Son Ekran:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

                } else if (result.getStatus() == ITestResult.SKIP) {
                    test.skip("Test ATLANDI: " + result.getName());
                }
            } catch (Exception e) {
                System.out.println("Screenshot alınamadı: " + e.getMessage());
            }

            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReportManager.flush();
        System.out.println("📊 Test raporu oluşturuldu: test-output/ klasörüne bakın!");
    }

    protected void capturePageTransition(String pageName) {
        try {
            String base64Screenshot = ScreenshotHelper.captureBase64Screenshot(driver);
            test.info(pageName + " sayfası:",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
        } catch (Exception e) {
            test.warning("Screenshot alınamadı: " + e.getMessage());
        }
    }
}