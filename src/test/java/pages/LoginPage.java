package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage {

    AndroidDriver driver;


    private By tcFieldLocator = By.id("com.personal.testapp:id/tcField");
    private By passwordFieldLocator = By.id("com.personal.testapp:id/passwordField");
    private By forgotPasswordLinkLocator = By.id("com.personal.testapp:id/forgotPasswordLink");
    private By rememberMeCheckboxLocator = By.id("com.personal.testapp:id/rememberMeCheckbox");
    private By loginButtonLocator = By.id("com.personal.testapp:id/loginButton");
    private By resultTextLocator = By.id("com.personal.testapp:id/resultText");


    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }


    public void enterTC(String tc) {
        WebElement tcField = driver.findElement(tcFieldLocator);
        tcField.clear();
        tcField.sendKeys(tc);
    }

    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(passwordFieldLocator);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickRememberMe() {
        driver.findElement(rememberMeCheckboxLocator).click();
    }

    public void clickForgotPassword() {
        driver.findElement(forgotPasswordLinkLocator).click();
    }

    public void clickLoginButton() {
        driver.findElement(loginButtonLocator).click();
    }

    public String getResultText() {
        return driver.findElement(resultTextLocator).getText();
    }

    // Kompleks aksiyonlar
    public void login(String tc, String password) {
        enterTC(tc);
        enterPassword(password);
        clickLoginButton();
    }
}