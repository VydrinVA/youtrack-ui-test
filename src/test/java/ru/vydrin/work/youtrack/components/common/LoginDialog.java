package ru.vydrin.work.youtrack.components.common;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginDialog {

    private final WebDriver driver;

    private final WebDriverWait wait;

    @FindBy(css = "[data-test='username-field']")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button.auth-button[type='submit']")
    private WebElement loginButton;

    private final By errorLocator =
            By.cssSelector(".header__text__error");

    @FindBy(xpath="//iframe[@class='ring-ui-manager-iFrame_ca3c']")
    private WebElement authFrame;

    public LoginDialog(WebDriver driver) {
        this.driver = driver;

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {
        switchToAuthFrame();

        try {
            wait.until(
                    ExpectedConditions.visibilityOf(usernameField)
            ).sendKeys(username);

            passwordField.sendKeys(password);

            wait.until(
                    ExpectedConditions.elementToBeClickable(loginButton)
            ).click();

        } finally {
            driver.switchTo().defaultContent();
        }
    }

    public String errorMessage() {
        switchToAuthFrame();

        try {
            return wait
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> {
                        String text = d.findElement(errorLocator)
                                .getText()
                                .trim();

                        return text.isEmpty() ? null : text;
                    });

        } finally {
            driver.switchTo().defaultContent();
        }
    }

    public boolean isOpen() {
        return usernameField.isDisplayed();
    }

    private void switchToAuthFrame() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                        authFrame
                )
        );
    }
}