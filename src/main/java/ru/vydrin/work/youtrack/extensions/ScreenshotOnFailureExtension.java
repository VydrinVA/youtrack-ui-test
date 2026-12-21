package ru.vydrin.work.youtrack.extensions;

import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import ru.vydrin.work.youtrack.BaseTest;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class ScreenshotOnFailureExtension implements AfterTestExecutionCallback {
    @Override
    public void afterTestExecution(ExtensionContext context) {

        if (context.getExecutionException().isEmpty()) {
            return;
        }

        BaseTest test = (BaseTest) context.getRequiredTestInstance();

        WebDriver driver = test.getDriver();

        if (driver == null) {
            return;
        }

        try {
            Path directory = Path.of("target", "screenshots");
            Files.createDirectories(directory);

            String testName = context.getRequiredTestClass()
                    .getSimpleName() + "_" +
                    context.getRequiredTestMethod().getName();

            Path screenshot = directory.resolve(testName + "_" + UUID.randomUUID() + ".png");

            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Files.write(screenshot, image);

            System.out.println("Failure screenshot: " + screenshot.toAbsolutePath());

        } catch (Exception e) {
            System.err.println("Не удалось сохранить скриншот: " + e.getMessage());
        }
    }
}
