package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    // Raporu başlat
    public static ExtentReports createInstance() {
        // Rapor dosyası adı (tarih-saat ile)
        String timestamp = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss").format(new Date());
        String fileName = "TestReport_" + timestamp + ".html";
        String reportPath = System.getProperty("user.dir") + "/test-output/" + fileName;

        // HTML rapor ayarları
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("Mobil Test Raporu");
        sparkReporter.config().setReportName("TestApp Otomasyon Raporu");
        sparkReporter.config().setEncoding("UTF-8");

        // Extent Reports oluştur
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Sistem bilgileri
        extent.setSystemInfo("Tester", "Okhan");
        extent.setSystemInfo("Platform", "Android");
        extent.setSystemInfo("Uygulama", "TestApp");
        extent.setSystemInfo("Ortam", "Local Emulator");

        return extent;
    }

    // Test başlat
    public static ExtentTest createTest(String testName, String description) {
        test = extent.createTest(testName, description);
        return test;
    }

    // Raporu kaydet
    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}