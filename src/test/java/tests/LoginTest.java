package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExtentReportManager;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Başarılı giriş testi")
    public void testSuccessfulLogin() {
        test = ExtentReportManager.createTest("Başarılı Giriş Testi",
                "Doğru TC ve şifre ile giriş yapılabilmeli ve Dashboard'a geçiş yapılmalı");
        test.info("Test başladı");

        capturePageTransition("Login Ekranı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("TC ve şifre giriliyor");
        loginPage.login("12345678901", "111111");

        // ✨ DİNAMİK BEKLEME
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        test.info("Dashboard'a geçiş kontrol ediliyor");
        DashboardPage dashboardPage = new DashboardPage(driver);

        boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();
        test.info("Dashboard görünüyor mu: " + isDashboardDisplayed);

        Assert.assertTrue(isDashboardDisplayed,
                "Giriş başarılı olunca Dashboard ekranına geçilmeli!");

        test.pass("Giriş başarılı ve Dashboard'a geçildi!");
    }

    @Test(priority = 2, description = "Boş alan kontrolü")
    public void testEmptyFields() {
        test = ExtentReportManager.createTest("Boş Alan Kontrolü",
                "Boş alanlarla giriş yapılamamalı");
        test.info("Test başladı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("Hiçbir alan doldurulmadan login butonuna basılıyor");
        loginPage.clickLoginButton();

        // ✨ DİNAMİK BEKLEME
        test.info("Hata mesajı bekleniyor...");
        By resultTextLocator = By.id("com.personal.testapp:id/resultText");
        waitHelper.waitForElementVisible(resultTextLocator, 3);

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("tüm alanları"),
                "Boş alan uyarısı görünmeli!");

        test.pass("Boş alan kontrolü başarılı!");
    }

    @Test(priority = 3, description = "Yanlış TC kontrolü")
    public void testInvalidTC() {
        test = ExtentReportManager.createTest("Geçersiz TC Testi",
                "11 haneden kısa TC ile giriş yapılamamalı");
        test.info("Test başladı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("Kısa TC giriliyor: 123");
        loginPage.login("123", "111111");

        // ✨ DİNAMİK BEKLEME
        test.info("Hata mesajı bekleniyor...");
        By resultTextLocator = By.id("com.personal.testapp:id/resultText");
        waitHelper.waitForElementVisible(resultTextLocator, 3);

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("11 haneli"),
                "TC 11 haneli olmalı uyarısı görünmeli!");

        test.pass("Geçersiz TC kontrolü başarılı!");
    }

    @Test(priority = 4, description = "Yanlış şifre kontrolü")
    public void testWrongPassword() {
        test = ExtentReportManager.createTest("Yanlış Şifre Testi",
                "Yanlış şifre ile giriş yapılamamalı");
        test.info("Test başladı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("Yanlış şifre giriliyor");
        loginPage.login("12345678901", "wrongpass");

        // ✨ DİNAMİK BEKLEME
        test.info("Hata mesajı bekleniyor...");
        By resultTextLocator = By.id("com.personal.testapp:id/resultText");
        waitHelper.waitForElementVisible(resultTextLocator, 3);

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("hatalı"),
                "Hatalı giriş mesajı görünmeli!");

        test.pass("Yanlış şifre kontrolü başarılı!");
    }

    @Test(priority = 5, description = "Şifremi unuttum linki testi")
    public void testForgotPasswordLink() {
        test = ExtentReportManager.createTest("Şifremi Unuttum Testi",
                "Şifremi unuttum linkine tıklanabilmeli");
        test.info("Test başladı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("Şifremi unuttum linkine tıklanıyor");
        loginPage.clickForgotPassword();

        // ✨ DİNAMİK BEKLEME
        test.info("Şifre sıfırlama mesajı bekleniyor...");
        By resultTextLocator = By.id("com.personal.testapp:id/resultText");
        waitHelper.waitForElementVisible(resultTextLocator, 3);

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("sıfırlama"),
                "Şifre sıfırlama mesajı görünmeli!");

        test.pass("Şifremi unuttum linki çalışıyor!");
    }

    @Test(priority = 6, description = "Beni hatırla checkbox testi")
    public void testRememberMeCheckbox() {
        test = ExtentReportManager.createTest("Beni Hatırla Testi",
                "Beni hatırla checkbox işaretlenebilmeli");
        test.info("Test başladı");

        LoginPage loginPage = new LoginPage(driver);

        test.info("TC, şifre giriliyor ve beni hatırla işaretleniyor");
        loginPage.enterTC("12345678901");
        loginPage.enterPassword("111111");
        loginPage.clickRememberMe();
        loginPage.clickLoginButton();

        // ✨ DİNAMİK BEKLEME (Statik bekleme kaldırıldı!)
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        test.info("Dashboard'a geçiş kontrol ediliyor");
        DashboardPage dashboardPage = new DashboardPage(driver);

        boolean isDashboardDisplayed = dashboardPage.isDashboardDisplayed();
        test.info("Dashboard görünüyor mu: " + isDashboardDisplayed);

        Assert.assertTrue(isDashboardDisplayed,
                "Beni hatırla ile giriş yapılınca Dashboard'a geçilmeli!");

        test.pass("Beni hatırla özelliği çalışıyor!");
    }
}