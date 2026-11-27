package ru.vydrin.work.youtrack.util;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.vydrin.work.youtrack.util.api.YouTrackApiClient;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@ExtendWith(ScreenshotOnFailureExtension.class)
public class BaseTest {

    protected WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeEach
    void setUp() {
        Properties props = new Properties();

        try (InputStream input = YouTrackApiClient.class.getClassLoader()
                .getResourceAsStream("test.properties")){
            props.load(input);
        } catch (IOException ex) {
            System.out.println("Unable to read test.properties");
        }

        driver = new ChromeDriver();

        driver.get(props.getProperty("youtrack.url"));
    }

    @AfterEach
    void tearDown() {
        if (driver != null)
            driver.quit();
    }
}
