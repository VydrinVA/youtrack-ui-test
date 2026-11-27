package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateIssue {

    private final WebDriver driver;

    private final WebDriverWait wait;

    @FindBy(xpath="//textarea[@data-test='summary']")
    private WebElement summary;

    @FindBy(xpath="//button[normalize-space(.)='Create' and @data-test='submit-button']")
    private WebElement createButton;

    public CreateIssue(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    public IssueDetails createIssue(String summaryText) {
        wait.until(
                ExpectedConditions.visibilityOf(summary)
        ).sendKeys(summaryText);

        wait.until(
                ExpectedConditions.elementToBeClickable(createButton)
        ).click();

        return IssueDetails.afterCreation(driver);
    }
}
