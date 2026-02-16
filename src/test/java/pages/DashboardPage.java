package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DashboardPage {

    AndroidDriver driver;

    // LOCATOR'LAR
    private By welcomeTextLocator = By.id("com.personal.testapp:id/welcomeText");
    private By userInfoTextLocator = By.id("com.personal.testapp:id/userInfoText");
    private By profileButtonLocator = By.id("com.personal.testapp:id/profileButton");
    private By settingsButtonLocator = By.id("com.personal.testapp:id/settingsButton");
    private By logoutButtonLocator = By.id("com.personal.testapp:id/logoutButton");
    private By dashboardResultTextLocator = By.id("com.personal.testapp:id/dashboardResultText");

    // CONSTRUCTOR
    public DashboardPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // GET METODLARI
    public String getWelcomeText() {
        return driver.findElement(welcomeTextLocator).getText();
    }

    public String getUserInfoText() {
        return driver.findElement(userInfoTextLocator).getText();
    }

    public String getDashboardResultText() {
        return driver.findElement(dashboardResultTextLocator).getText();
    }

    // ACTION METODLARI
    public void clickProfile() {
        driver.findElement(profileButtonLocator).click();
    }

    public void clickSettings() {
        driver.findElement(settingsButtonLocator).click();
    }

    public void clickLogout() {
        driver.findElement(logoutButtonLocator).click();
    }

    // VERIFICATION METODLARI
    public boolean isDashboardDisplayed() {
        try {
            return driver.findElement(welcomeTextLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserInfoCorrect(String expectedTC) {
        String userInfo = getUserInfoText();
        return userInfo.contains(expectedTC);
    }
}