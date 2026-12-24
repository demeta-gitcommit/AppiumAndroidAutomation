package mobil.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Optional;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties MOBILE = loadProperties("config/mobile.properties");
    private static final Properties TEST_DATA = loadProperties("testdata/test-data.properties");

    private ConfigReader() {
    }

    public static String getMobileConfig(String key) {
        String value = envOrDefault(key, MOBILE.getProperty(key));
        if (value == null) {
            throw new IllegalStateException("Missing mobile properties key: " + key);
        }
        return value;
    }

    public static String getTestData(String key) {
        String value = TEST_DATA.getProperty(key);
        if (value == null) {
            throw new IllegalStateException("Missing test data key: " + key);
        }
        return value;
    }

    public static int getMobileConfigAsInt(String key) {
        return Integer.parseInt(getMobileConfig(key));
    }

    public static boolean getMobileConfigAsBoolean(String key) {
        return Boolean.parseBoolean(getMobileConfig(key));
    }

    public static Path getAppAbsolutePath() {
        return Path.of(getMobileConfig("app.path")).toAbsolutePath().normalize();
    }

    private static Properties loadProperties(String path) {
        Properties properties = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Properties file not found: " + path);
            }
            properties.load(in);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load properties: " + path, e);
        }
    }

    private static String envOrDefault(String key, String fallback) {
        String env = key.replace('.', '_').toUpperCase(Locale.ROOT);
        return Optional.ofNullable(System.getenv(env))
                .filter(v -> !v.isBlank())
                .orElse(fallback);
    }
}
