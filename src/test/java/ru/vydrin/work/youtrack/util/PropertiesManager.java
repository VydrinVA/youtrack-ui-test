package ru.vydrin.work.youtrack.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesManager {

    public static Properties getTestProperties() {
        Properties props = new Properties();

        try (InputStream input = PropertiesManager.class.getClassLoader()
                .getResourceAsStream("test.properties")){
            props.load(input);
        } catch (IOException ex) {
            System.out.println("Unable to read test.properties");
        }
        return props;
    }
}
