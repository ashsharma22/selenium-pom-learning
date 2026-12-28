package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads settings from config.properties. A -Dkey=value overrides the file. */
public final class ConfigReader {

    private static final Properties PROPS = load();

    private ConfigReader() {
    }

    public static String get(String key) {
        String value = System.getProperty(key, PROPS.getProperty(key));   // ★ KEY LOGIC
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    private static Properties load() {
        Properties props = new Properties();
        try (InputStream file = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (file == null) {
                throw new IllegalStateException("config.properties not found");
            }
            props.load(file);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read config.properties", e);
        }
    }
}