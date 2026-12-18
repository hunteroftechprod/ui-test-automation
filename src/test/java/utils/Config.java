package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties VALUES = new Properties();
    static {
        try (InputStream input = Config.class.getResourceAsStream("/config.properties")) {
            if (input == null) throw new IllegalStateException("config.properties not found");
            VALUES.load(input);
        } catch (IOException e) { throw new ExceptionInInitializerError(e); }
    }
    private Config() {}
    public static String get(String key) {
        String value = System.getProperty(key, VALUES.getProperty(key));
        if (value == null) throw new IllegalArgumentException("Unknown configuration: " + key);
        return value.trim();
    }
    public static int seconds(String key) { return Integer.parseInt(get(key)); }
    public static boolean flag(String key) { return Boolean.parseBoolean(get(key)); }
}
