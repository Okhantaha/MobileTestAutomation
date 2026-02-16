package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";

    // Static block: Class yüklendiğinde config dosyasını oku
    static {
        try {
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);
            properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("config.properties dosyası okunamadı! Path: " + CONFIG_FILE_PATH);
        }
    }

    /**
     * Config dosyasından property değerini al
     * @param key Property key
     * @return Property değeri
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("'" + key + "' property'si config.properties'de bulunamadı!");
        }
        return value;
    }

    /**
     * Config dosyasından property değerini al, yoksa default değer döndür
     * @param key Property key
     * @param defaultValue Default değer
     * @return Property değeri veya default değer
     */
    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return (value != null) ? value : defaultValue;
    }

    /**
     * Integer property değerini al
     */
    public static int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }

    /**
     * Boolean property değerini al
     */
    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }

    /**
     * Appium URL
     */
    public static String getAppiumUrl() {
        return getProperty("appium.url");
    }

    /**
     * Device Name
     */
    public static String getDeviceName() {
        return getProperty("device.name");
    }

    /**
     * Platform Name
     */
    public static String getPlatformName() {
        return getProperty("platform.name");
    }

    /**
     * App Path (tam path ile)
     */
    public static String getAppPath() {
        return System.getProperty("user.dir") + "/" + getProperty("app.path");
    }

    /**
     * Automation Name
     */
    public static String getAutomationName() {
        return getProperty("automation.name");
    }

    /**
     * No Reset
     */
    public static boolean getNoReset() {
        return getBooleanProperty("no.reset");
    }

    /**
     * Full Reset
     */
    public static boolean getFullReset() {
        return getBooleanProperty("full.reset");
    }

    /**
     * Implicit Wait Timeout
     */
    public static int getImplicitWait() {
        return getIntProperty("implicit.wait");
    }

    /**
     * Default Timeout
     */
    public static int getDefaultTimeout() {
        return getIntProperty("default.timeout");
    }

    /**
     * Valid TC
     */
    public static String getValidTC() {
        return getProperty("valid.tc");
    }

    /**
     * Valid Password
     */
    public static String getValidPassword() {
        return getProperty("valid.password");
    }
}