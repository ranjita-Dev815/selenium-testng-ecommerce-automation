package com.qa.base;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load config.properties", e);
        }
    }

    /** A -Dkey=value on the command line overrides the file. */
    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }
}
