package conf;

import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {

    private static final Properties properties = new Properties();

    static {
        try (InputStream is = TestConfig.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (is == null) {
                throw new RuntimeException("application.properties не найден");
            }

            properties.load(is);

        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки application.properties", e);
        }
    }

    private TestConfig() {
    }

    public static String getRuBaseUrl() {
        return properties.getProperty("web.base.ru.url");
    }

    public static String getEnBaseUrl() {
        return properties.getProperty("web.base.en.url");
    }

    public static String getAppiumUrl() {
        return properties.getProperty("appium.url");
    }

    public static String getPlatformName() {
        return properties.getProperty("android.platform.name");
    }

    public static String getPlatformVersion() {
        return properties.getProperty("android.platform.version");
    }

    public static String getDeviceName() {
        return properties.getProperty("android.device.name");
    }

    public static String getAutomationName() {
        return properties.getProperty("android.automation.name");
    }

    public static String getAppPackage() {
        return properties.getProperty("android.app.package");
    }

    public static String getAppActivity() {
        return properties.getProperty("android.app.activity");
    }

    public static String getAppPath() {
        return properties.getProperty("android.app.path");
    }
}

