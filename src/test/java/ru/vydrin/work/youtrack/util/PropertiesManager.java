package ru.vydrin.work.youtrack.util;

import ru.vydrin.work.youtrack.util.api.YouTrackApiClient;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesManager {

    public static Properties getTestProperties() {
        Properties props = new Properties();

        try (InputStream input = YouTrackApiClient.class.getClassLoader()
                .getResourceAsStream("test.properties")){
            props.load(input);
        } catch (IOException ex) {
            System.out.println("Unable to read test.properties");
        }
        return props;
    }
}
