package ru.vydrin.work.youtrack.components.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.vydrin.work.youtrack.pages.IssuesPage;

import java.time.Duration;

public class SideMenu {

    private final WebDriver driver;

    private final WebDriverWait wait;

    @FindBy(xpath="//button[normalize-space(.)='Log in']")
    private WebElement loginButton;

    @FindBy(xpath="//a[@href='issues']")
    private WebElement issues;

    public SideMenu(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    public LoginDialog openLoginDialog() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();

        return new LoginDialog(driver);
    }

    private By userButton(String displayName) {
        return By.xpath(
                "//button[@aria-haspopup='true']" +
                        "[.//span[normalize-space(.)='" + displayName + "']]"
        );
    }

    public void waitUntilAuthenticated(String displayName) {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        userButton(displayName)
                )
        );
    }

    public UserMenu openUserMenu(String displayName) {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        userButton(displayName)
                )
        ).click();

        return new UserMenu(driver);
    }

    public IssuesPage openIssuePage() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        issues
                )
        ).click();

        return new IssuesPage(driver);
    }
}
