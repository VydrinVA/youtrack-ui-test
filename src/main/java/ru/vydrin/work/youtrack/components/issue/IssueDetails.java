package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class IssueDetails extends WebComponent {

    private static final By CREATE_DIALOG = By.xpath("//div[@role='dialog']");

    private static final By ISSUE_CONTAINER = By.xpath("//div[@data-test='issue-container']");

    private static final By PAGE_CONTAINER = By.xpath("//div[@id='react-root']");

    @FindBy(xpath="//h1[@data-test='ticket-summary']")
    private WebElement summary;

    @FindBy(xpath="//a[@data-test='ring-link' and starts-with(text(), 'DEMO-')]")
    private WebElement issueId;

    @FindBy(xpath="//div[@data-test='field' and @aria-label='State']//button[@role='combobox']")
    private WebElement stateLocator;

    @FindBy(xpath = "//button[@data-test='edit-issue-button']")
    private WebElement editButton;

    @FindBy(xpath = "//button[@data-test='save-button']")
    private WebElement saveButtonLocator;

    @FindBy(xpath = "//textarea[@data-test='summary']")
    private WebElement summaryTextareaLocator;

    private IssueDetails(
            WebDriver driver,
            By containerLocator
    ) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(containerLocator));
    }

    public static IssueDetails afterCreation(WebDriver driver) {
        return new IssueDetails(driver, CREATE_DIALOG);
    }

    public static IssueDetails fromIssuesTable(WebDriver driver) {
        return new IssueDetails(driver, ISSUE_CONTAINER);
    }

    public static IssueDetails byLink(WebDriver driver) {
        return new IssueDetails(driver, PAGE_CONTAINER);
    }

    public String getSummary() {
        return wait.until(ExpectedConditions.visibilityOf(summary)).getText();
    }

    public String getIssueId() {
        return wait.until(ExpectedConditions.visibilityOf(issueId)).getText();
    }

    public void setSummary(String newSummary) {
        wait.until(ExpectedConditions.elementToBeClickable(editButton));

        editButton.click();

        wait.until(ExpectedConditions.elementToBeClickable(summaryTextareaLocator));

        summaryTextareaLocator.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));

        summaryTextareaLocator.sendKeys(newSummary);

        saveButtonLocator.click();
    }

    public String getState() {
        return wait.until(ExpectedConditions.visibilityOf(stateLocator))
                .getDomAttribute("aria-label");
    }

    public IssueStateMenu getIssueStateMenu() {
        wait.until(
                ExpectedConditions.elementToBeClickable(stateLocator)
        ).click();

        return new IssueStateMenu(driver);
    }
}
