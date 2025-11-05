package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    public static void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream("src\\test\\java\\resources\\config-qa.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties");
        }
    }

    public static String get(String key) {
        if (properties == null) {
            loadConfig();
        }
        return properties.getProperty(key);
    }
}

