package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IssueStateMenu {

    private final WebDriverWait wait;

    private static final By POPUP = By.cssSelector("[data-test='ring-popup'][data-test-shown='true']");

    public IssueStateMenu(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(POPUP)
        );
    }

    public void changeState(String state) {

        By optionLocator = By.xpath(
                ".//span[@data-test='ring-list-item-label' " +
                        "and normalize-space(.)=" +
                        Quotes.escape(state) +
                        "]/ancestor::button[1]"
        );

        WebElement popup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(POPUP)
        );

        WebElement button = popup.findElement(optionLocator);

        wait.until(
                ExpectedConditions.elementToBeClickable(button)
        ).click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(POPUP)
        );
    }
}