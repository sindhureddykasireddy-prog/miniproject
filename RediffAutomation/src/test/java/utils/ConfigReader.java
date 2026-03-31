package utils;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private Properties properties;

    public ConfigReader() {
        try {
        	InputStream fis = getClass().getClassLoader().getResourceAsStream("config.properties");

            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("CRITICAL: config.properties not found! Check src/test/resources.");
            e.printStackTrace();
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value;
    }
}