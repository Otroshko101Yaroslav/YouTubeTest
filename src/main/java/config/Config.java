package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    public static final String DEFAULT_YOUTUBE_URL = "https://www.youtube.com/";
    public static final int DEFAULT_IMPLICIT_WAIT = 10;
    public static final int DEFAULT_EXPLICIT_WAIT = 10;
    public static final int DEFAULT_PAGE_LOAD_TIMEOUT = 30;
    public static final String DEFAULT_BROWSER = "chrome";
    public static final boolean DEFAULT_HEADLESS = false;
    private static final String YOUTUBE_URL_KEY = "youtube.url";
    private static final String IMPLICIT_WAIT_KEY = "implicit.wait";
    private static final String EXPLICIT_WAIT_KEY = "explicit.wait";
    private static final String PAGE_LOAD_TIMEOUT_KEY = "page.load.timeout";
    private static final String BROWSER_KEY = "browser";
    private static final String HEADLESS_KEY = "headless";
    
    private static final String CONFIG_FILE = "src/test/resources/config.properties";
    private static Properties properties;

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file", e);
        }
    }

    public static String getProperty(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null) {
            return systemValue;
        }
        
        String fileValue = properties.getProperty(key);
        if (fileValue != null) {
            return fileValue;
        }
        
        return null;
    }

    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }

    public static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }

    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }

    public static String getYouTubeUrl() {
        return getProperty(YOUTUBE_URL_KEY, DEFAULT_YOUTUBE_URL);
    }

    public static int getImplicitWait() {
        return getIntProperty(IMPLICIT_WAIT_KEY, DEFAULT_IMPLICIT_WAIT);
    }

    public static int getExplicitWait() {
        return getIntProperty(EXPLICIT_WAIT_KEY, DEFAULT_EXPLICIT_WAIT);
    }

    public static int getPageLoadTimeout() {
        return getIntProperty(PAGE_LOAD_TIMEOUT_KEY, DEFAULT_PAGE_LOAD_TIMEOUT);
    }

    public static String getBrowser() {
        return getProperty(BROWSER_KEY, DEFAULT_BROWSER);
    }

    public static boolean isHeadless() {
        return getBooleanProperty(HEADLESS_KEY, DEFAULT_HEADLESS);
    }

}
