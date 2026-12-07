package ru.vydrin.work.youtrack.components.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserMenu extends WebComponent {
    @FindBy(xpath="//button[normalize-space(.)='Log out']")
    private WebElement logoutButton;

    public UserMenu(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLogoutAvailable() {
        return wait.until(
                ExpectedConditions.visibilityOf(logoutButton)
        ).isDisplayed();
    }

    public void logout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();
    }
}
