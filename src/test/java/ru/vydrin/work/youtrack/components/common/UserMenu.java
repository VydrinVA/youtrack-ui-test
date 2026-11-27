package ru.vydrin.work.youtrack.components.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UserMenu {
    private final WebDriverWait wait;

    @FindBy(xpath="//button[normalize-space(.)='Log out']")
    private WebElement logoutButton;

    public UserMenu(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    public boolean isLogoutAvailable() {
        return wait.until(
                ExpectedConditions.visibilityOf(logoutButton)
        ).isDisplayed();
    }

    public void logout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        logoutButton
                )
        ).click();


    }
}
