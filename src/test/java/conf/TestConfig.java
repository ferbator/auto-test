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
}

