package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExtentReportManager;

public class DashboardTest extends BaseTest {

    @Test(priority = 1, description = "Login'den Dashboard'a geçiş testi")
    public void testLoginToDashboard() {
        test = ExtentReportManager.createTest("Login to Dashboard",
                "Başarılı giriş sonrası Dashboard ekranına geçiş yapılmalı");
        test.info("Test başladı");

        // Login ekranının yüklenmesini bekle
        test.info("Login ekranı yükleniyor...");
        waitHelper.waitForLoginPage();

        // Login ekranı SS
        capturePageTransition("Login Ekranı");
        LoginPage loginPage = new LoginPage(driver);

        test.info("Giriş bilgileri giriliyor");
        loginPage.login("12345678901", "111111");

        // Dashboard görününe kadar bekle
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Dashboard ekranı kontrol ediliyor");
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard ekranı görünmeli!");

        String welcomeText = dashboardPage.getWelcomeText();
        test.info("Hoşgeldin mesajı: " + welcomeText);
        Assert.assertEquals(welcomeText, "Hoş Geldiniz!",
                "Hoşgeldin mesajı doğru olmalı!");

        test.pass("Dashboard'a başarıyla geçildi!");
    }

    @Test(priority = 2, description = "Dashboard'da kullanıcı bilgisi kontrolü")
    public void testDashboardUserInfo() {
        test = ExtentReportManager.createTest("Dashboard Kullanıcı Bilgisi",
                "Dashboard'da doğru TC bilgisi görünmeli");
        test.info("Test başladı");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("12345678901", "111111");

        // Dashboard görününe kadar bekle
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Kullanıcı TC bilgisi kontrol ediliyor");
        String userInfo = dashboardPage.getUserInfoText();
        test.info("Kullanıcı bilgisi: " + userInfo);

        Assert.assertTrue(dashboardPage.isUserInfoCorrect("12345678901"),
                "TC bilgisi doğru görünmeli!");

        test.pass("Kullanıcı bilgisi doğru!");
    }

    @Test(priority = 3, description = "Profil butonu testi")
    public void testProfileButton() {
        test = ExtentReportManager.createTest("Profil Butonu",
                "Profil butonuna tıklanabilmeli");
        test.info("Test başladı");

        // Login ve Dashboard'a geç
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("12345678901", "111111");

        // Dashboard görününe kadar bekle
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        // Dashboard açılınca SS çek
        capturePageTransition("Dashboard Ekranı");

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Profil butonuna tıklanıyor");
        dashboardPage.clickProfile();

        // Result text görününe kadar bekle
        test.info("Profil mesajı bekleniyor...");
        By dashboardResultText = By.id("com.personal.testapp:id/dashboardResultText");
        waitHelper.waitForElementVisible(dashboardResultText, 5);

        String resultText = dashboardPage.getDashboardResultText();
        test.info("Sonuç mesajı: " + resultText);

        Assert.assertTrue(resultText.contains("Profil"),
                "Profil mesajı görünmeli!");

        test.pass("Profil butonu çalışıyor!");
    }

    @Test(priority = 4, description = "Ayarlar butonu testi")
    public void testSettingsButton() {
        test = ExtentReportManager.createTest("Ayarlar Butonu",
                "Ayarlar butonuna tıklanabilmeli");
        test.info("Test başladı");

        // Login ve Dashboard'a geç
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("12345678901", "111111");

        // Dashboard görününe kadar bekle
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        // Dashboard açılınca SS çek
        capturePageTransition("Dashboard Ekranı");

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Ayarlar butonuna tıklanıyor");
        dashboardPage.clickSettings();

        // Result text görününe kadar bekle
        test.info("Ayarlar mesajı bekleniyor...");
        By dashboardResultText = By.id("com.personal.testapp:id/dashboardResultText");
        waitHelper.waitForElementVisible(dashboardResultText, 5);

        String resultText = dashboardPage.getDashboardResultText();
        test.info("Sonuç mesajı: " + resultText);

        Assert.assertTrue(resultText.contains("Ayarlar"),
                "Ayarlar mesajı görünmeli!");

        test.pass("Ayarlar butonu çalışıyor!");
    }

    @Test(priority = 5, description = "Çıkış yapma testi")
    public void testLogout() {
        test = ExtentReportManager.createTest("Çıkış Yapma",
                "Çıkış butonuna tıklanınca Login ekranına dönülmeli");
        test.info("Test başladı");

        // Login ve Dashboard'a geç
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("12345678901", "111111");

        // Dashboard görününe kadar bekle
        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        // Dashboard SS (çıkış öncesi)
        capturePageTransition("Dashboard - Çıkış Öncesi");

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Çıkış butonuna tıklanıyor");
        dashboardPage.clickLogout();

        // Login ekranına dönüş bekle
        test.info("Login ekranına dönüş bekleniyor...");
        By loginButtonLocator = By.id("com.personal.testapp:id/loginButton");
        waitHelper.waitForElementVisible(loginButtonLocator, 10);

        // Login ekranına geri döndük mü kontrol et
        test.info("Login ekranına dönüş kontrol ediliyor");

        try {
            boolean isLoginButtonDisplayed = driver.findElement(loginButtonLocator).isDisplayed();

            if (isLoginButtonDisplayed) {
                test.pass("Başarıyla Login ekranına dönüldü!");
                Assert.assertTrue(true);
            } else {
                test.fail("Login butonu bulunamadı!");
                Assert.fail("Login ekranına dönülmedi!");
            }

        } catch (Exception e) {
            test.fail("Login ekranına dönülmedi! Hata: " + e.getMessage());
            Assert.fail("Login ekranına dönülmedi!");
        }
    }
}