package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotHelper {

    /**
     * Screenshot çeker ve dosya path'ini döner
     * @param driver AndroidDriver instance
     * @param screenshotName Screenshot dosya adı
     * @return Screenshot dosyasının tam path'i
     */
    public static String captureScreenshot(AndroidDriver driver, String screenshotName) {
        try {
            // Timestamp ekle
            String timestamp = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";

            // Screenshot klasörü oluştur
            String screenshotFolder = System.getProperty("user.dir") + "/test-output/screenshots/";
            File folder = new File(screenshotFolder);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Screenshot çek
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            // Hedef path
            String destination = screenshotFolder + fileName;
            File finalDestination = new File(destination);

            // Dosyayı kopyala
            Files.copy(source.toPath(), finalDestination.toPath());

            System.out.println("📸 Screenshot alındı: " + fileName);

            return destination;

        } catch (IOException e) {
            System.out.println("❌ Screenshot alınamadı: " + e.getMessage());
            return null;
        }
    }

    /**
     * Base64 formatında screenshot döner (Extent Report için)
     */
    public static String captureBase64Screenshot(AndroidDriver driver) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BASE64);
    }
}