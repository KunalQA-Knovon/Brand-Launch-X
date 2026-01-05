package org.BrandlaunchX.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoaderUtils {

    private static final ConfigLoaderUtils instance = new ConfigLoaderUtils();

    private final Properties props = new Properties();
    public ConfigLoaderUtils() {
        try (FileInputStream fis = new FileInputStream("src//config//environments//dev.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static ConfigLoaderUtils get(){
        return instance;
    }

    public String getValue(String key){
        String value = props.getProperty(key);
        if(value == null){
            throw new IllegalArgumentException("Missing config key:" + key);
        }
        return value;
    }
}
