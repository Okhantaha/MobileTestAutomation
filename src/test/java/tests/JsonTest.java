package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExtentReportManager;
import utils.JsonDataReader;
import utils.User;

public class JsonTest extends BaseTest {

    @Test(priority = 1, description = "JSON'dan valid user ile login")
    public void testValidUserFromJson() {
        test = ExtentReportManager.createTest("Valid User Login (JSON)",
                "JSON dosyasından valid user bilgisi alarak login testi");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("valid");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());
        test.info("TC: " + user.getTc());

        waitHelper.waitForLoginPage();
        LoginPage loginPage = new LoginPage(driver);

        test.info("Giriş yapılıyor...");
        loginPage.login(user.getTc(), user.getPassword());

        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard görünmeli!");

        test.pass("Valid user ile giriş başarılı!");
    }

    @Test(priority = 2, description = "JSON'dan invalid TC ile login")
    public void testInvalidTCFromJson() {
        test = ExtentReportManager.createTest("Invalid TC Login (JSON)",
                "JSON dosyasından invalid TC bilgisi alarak test");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("invalid_tc_short");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());
        test.info("TC: " + user.getTc());

        LoginPage loginPage = new LoginPage(driver);

        test.info("Hatalı TC ile giriş deneniyor...");
        loginPage.login(user.getTc(), user.getPassword());

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("11 haneli"),
                "TC 11 haneli uyarısı görünmeli!");

        test.pass("Invalid TC kontrolü başarılı!");
    }

    @Test(priority = 3, description = "JSON'dan invalid password ile login")
    public void testInvalidPasswordFromJson() {
        test = ExtentReportManager.createTest("Invalid Password Login (JSON)",
                "JSON dosyasından invalid password bilgisi alarak test");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("invalid_password");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());

        LoginPage loginPage = new LoginPage(driver);

        test.info("Hatalı şifre ile giriş deneniyor...");
        loginPage.login(user.getTc(), user.getPassword());

        String resultMessage = loginPage.getResultText();
        test.info("Sonuç mesajı: " + resultMessage);

        Assert.assertTrue(resultMessage.contains("hatalı"),
                "Hatalı giriş mesajı görünmeli!");

        test.pass("Invalid password kontrolü başarılı!");
    }

    @Test(priority = 4, description = "JSON'dan user1 ile login")
    public void testUser1FromJson() {
        test = ExtentReportManager.createTest("User1 Login (JSON)",
                "JSON dosyasından user1 bilgisi alarak login testi");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("user1");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());
        test.info("TC: " + user.getTc());
        test.info("Password: " + user.getPassword());
        test.info("Expected: " + user.getExpected());

        waitHelper.waitForLoginPage();
        LoginPage loginPage = new LoginPage(driver);

        test.info("User1 ile giriş yapılıyor...");
        loginPage.login(user.getTc(), user.getPassword());

        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);

        test.info("Dashboard kontrol ediliyor...");
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard görünmeli!");

        test.info("TC bilgisi kontrol ediliyor...");
        Assert.assertTrue(dashboardPage.isUserInfoCorrect(user.getTc()),
                "Dashboard'da doğru TC görünmeli!");

        test.pass("✅ User1 ile giriş başarılı!");
    }

    @Test(priority = 5, description = "Tüm kullanıcıları listele")
    public void testListAllUsers() {
        test = ExtentReportManager.createTest("List All Users (JSON)",
                "JSON'daki tüm kullanıcıları listele");
        test.info("Test başladı");

        test.info("JSON'dan tüm kullanıcılar alınıyor...");

        for (User user : JsonDataReader.getAllUsers()) {
            test.info("ID: " + user.getId() +
                    ", TC: " + user.getTc() +
                    ", Expected: " + user.getExpected() +
                    ", Description: " + user.getDescription());
        }

        test.info("Toplam kullanıcı sayısı: " + JsonDataReader.getUserCount());
        test.info("Başarılı kullanıcı sayısı: " + JsonDataReader.getSuccessUsers().size());
        test.info("Başarısız kullanıcı sayısı: " + JsonDataReader.getFailUsers().size());

        test.pass("Kullanıcı listesi başarıyla alındı!");
    }

    @Test(priority = 6, description = "JSON'dan user2 ile login")
    public void testUser2FromJson() {
        test = ExtentReportManager.createTest("User2 Login (JSON)",
                "JSON dosyasından user2 bilgisi alarak login testi");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("user2");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());
        test.info("TC: " + user.getTc());
        test.info("Password: " + user.getPassword());

        waitHelper.waitForLoginPage();
        LoginPage loginPage = new LoginPage(driver);

        test.info("User2 ile giriş yapılıyor...");
        loginPage.login(user.getTc(), user.getPassword());

        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard görünmeli!");

        Assert.assertTrue(dashboardPage.isUserInfoCorrect(user.getTc()),
                "Dashboard'da doğru TC görünmeli!");

        test.pass("✅ User2 ile giriş başarılı!");
    }

    @Test(priority = 7, description = "JSON'dan user3 ile login")
    public void testUser3FromJson() {
        test = ExtentReportManager.createTest("User3 Login (JSON)",
                "JSON dosyasından user3 bilgisi alarak login testi");
        test.info("Test başladı");

        User user = JsonDataReader.getUserById("user3");
        test.info("Kullanıcı JSON'dan alındı: " + user.getDescription());
        test.info("TC: " + user.getTc());
        test.info("Password: " + user.getPassword());

        waitHelper.waitForLoginPage();
        LoginPage loginPage = new LoginPage(driver);

        test.info("User3 ile giriş yapılıyor...");
        loginPage.login(user.getTc(), user.getPassword());

        test.info("Dashboard'a geçiş bekleniyor...");
        waitHelper.waitForDashboard();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard görünmeli!");

        Assert.assertTrue(dashboardPage.isUserInfoCorrect(user.getTc()),
                "Dashboard'da doğru TC görünmeli!");

        test.pass("✅ User3 ile giriş başarılı!");
    }
}