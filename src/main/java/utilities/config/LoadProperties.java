package utilities.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class LoadProperties {
    private static final String CONFIG_PATH = "src/main/resources/environmentSetUp.properties";
    private static final Properties environmentSetup = loadProperties(CONFIG_PATH);

    public static final String URL = getRequiredProperty("URL");
    public static final String BROWSER = getRequiredProperty("Browser");
    public static final String LoginDataPath = getRequiredProperty("LoginDataPath");
    public static final String FormDataPath = getRequiredProperty("FormDataPath");
    public static final int EXPLICIT_WAIT_SECONDS = getIntProperty("ExplicitWaitSeconds", 20);
    public static final int FLUENT_WAIT_SECONDS = getIntProperty("FluentWaitSeconds", 20);
    public static final int FLUENT_POLLING_MILLIS = getIntProperty("FluentPollingMillis", 500);

    private LoadProperties() {
    }

    public static Properties loadProperties(String path) {
        Properties pro = new Properties();
        try (FileInputStream stream = new FileInputStream(path)) {
            pro.load(stream);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load required properties file: " + path, e);
        }
        return pro;
    }

    public static String getProperty(String key) {
        String cliValue = System.getProperty(key);
        if (cliValue != null && !cliValue.trim().isEmpty()) {
            return cliValue.trim();
        }
        String envValue = System.getenv(key.toUpperCase());
        if (envValue != null && !envValue.trim().isEmpty()) {
            return envValue.trim();
        }
        String fileValue = environmentSetup.getProperty(key);
        return fileValue == null ? null : fileValue.trim();
    }

    public static String getRequiredProperty(String key) {
        String value = getProperty(key);
        if (value == null || value.isEmpty()) {
            throw new IllegalStateException("Missing required configuration key: " + key);
        }
        return value;
    }

    public static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        return (value == null || value.isEmpty()) ? defaultValue : Integer.parseInt(value);
    }
}
