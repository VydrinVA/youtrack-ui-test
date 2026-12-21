package ru.vydrin.work.youtrack.components.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.pages.AgilePage;
import ru.vydrin.work.youtrack.pages.IssuesPage;

public class SideMenu extends WebComponent {

    @FindBy(xpath = "//button[normalize-space(.)='Log in']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[@href='issues']")
    private WebElement issues;

    @FindBy(xpath = "//a[@href='agiles']")
    private WebElement agileButton;

    @FindBy(xpath="//*[@data-test='ring-dropdown ring-profile']//button[@aria-haspopup='true']")
    private WebElement userButton;

    public SideMenu(WebDriver driver) {
        super(driver);
    }

    public LoginDialog openLoginDialog() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();

        return new LoginDialog(driver);
    }

    public void waitUntilAuthenticated(String displayName) {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.visibilityOf(userButton)
        );
    }

    public UserMenu openUserMenu(String displayName) {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(userButton)
        ).click();

        return new UserMenu(driver);
    }

    public IssuesPage openIssuePage() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(issues)
        ).click();

        return new IssuesPage(driver);
    }

    public AgilePage openAgilePage() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(agileButton)
        ).click();

        return new AgilePage(driver);
    }
}
