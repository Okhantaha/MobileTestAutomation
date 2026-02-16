package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitHelper {

    private AndroidDriver driver;
    private static final int DEFAULT_TIMEOUT = 10; // saniye

    public WaitHelper(AndroidDriver driver) {
        this.driver = driver;
    }

    /**
     * Element görününe kadar bekle
     */
    public WebElement waitForElementVisible(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Element görününe kadar bekle (default timeout)
     */
    public WebElement waitForElementVisible(By locator) {
        return waitForElementVisible(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Element tıklanabilir olana kadar bekle
     */
    public WebElement waitForElementClickable(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Element tıklanabilir olana kadar bekle (default timeout)
     */
    public WebElement waitForElementClickable(By locator) {
        return waitForElementClickable(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Login ekranının yüklenmesini bekle
     */
    public void waitForLoginPage() {
        By loginButtonLocator = By.id("com.personal.testapp:id/loginButton");
        waitForElementVisible(loginButtonLocator, 10);
    }

    /**
     * Dashboard'a geçişi bekle (Login'den Dashboard'a)
     */
    public void waitForDashboard() {
        By dashboardWelcomeText = By.id("com.personal.testapp:id/welcomeText");
        waitForElementVisible(dashboardWelcomeText, 10);
    }

    /**
     * Login sayfasında result text mesajını bekle
     */
    public void waitForResultMessage() {
        By resultTextLocator = By.id("com.personal.testapp:id/resultText");
        waitForElementVisible(resultTextLocator, 5);
    }
}