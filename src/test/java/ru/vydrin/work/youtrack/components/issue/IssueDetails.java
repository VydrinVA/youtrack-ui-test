package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IssueDetails {

    private final WebDriver driver;

    private final WebDriverWait wait;

    private final By containerLocator;

    private static final By CREATE_DIALOG = By.cssSelector("[role='dialog']");

    private static final By ISSUE_CONTAINER = By.cssSelector("[data-test='issue-container']");

    private static final By SUMMARY = By.cssSelector("[data-test='ticket-summary']");

    private static final By ISSUE_ID = By.cssSelector("a[data-test='ring-link'][href^='issue/']");

    private static final By stateLocator = By.cssSelector("[data-test='field'][aria-label='State'] button[role='combobox']");

    private final By saveButtonLocator = By.xpath("//button[@data-test='save-button']");

    private final By editButtonLocator = By.xpath("//button[@data-test='edit-issue-button']");

    private final By summaryTextareaLocator = By.xpath("//textarea[@data-test='summary']");

    private IssueDetails(
            WebDriver driver,
            By containerLocator
    ) {
        this.driver = driver;
        this.containerLocator = containerLocator;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        containerLocator
                )
        );

        PageFactory.initElements(driver, this);
    }

    public static IssueDetails afterCreation(WebDriver driver) {
        return new IssueDetails(driver, CREATE_DIALOG);
    }

    public static IssueDetails fromIssuesTable(WebDriver driver) {
        return new IssueDetails(driver, ISSUE_CONTAINER);
    }

    private String getVisibleText(By locator) {
        return wait
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    for (WebElement container :
                            d.findElements(containerLocator)) {

                        if (!container.isDisplayed()) {
                            continue;
                        }

                        for (WebElement element :
                                container.findElements(locator)) {

                            if (element.isDisplayed()) {
                                String text = element.getText().trim();

                                if (!text.isEmpty()) {
                                    return text;
                                }
                            }
                        }
                    }

                    return null;
                });
    }

    public String getSummary() {
        return getVisibleText(SUMMARY);
    }

    public String getIssueId() {
        return getVisibleText(ISSUE_ID);
    }

    public void setSummary(String newSummary) {
        wait.until(ExpectedConditions.elementToBeClickable(editButtonLocator));

        driver.findElement(editButtonLocator).click();

        wait.until(ExpectedConditions.elementToBeClickable(summaryTextareaLocator));

        driver.findElement(summaryTextareaLocator).sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));

        driver.findElement(summaryTextareaLocator).sendKeys(newSummary);

        driver.findElement(saveButtonLocator).click();
    }

    public String getState() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        stateLocator
                )
        ).getDomAttribute("aria-label");
    }

    public IssueStateMenu getIssueStateMenu() {
        wait.until(
                ExpectedConditions.elementToBeClickable(stateLocator)
        ).click();

        return new IssueStateMenu(driver);
    }
}
