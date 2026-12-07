package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class CreateIssue extends WebComponent {
    @FindBy(xpath="//textarea[@data-test='summary']")
    private WebElement summary;

    @FindBy(xpath="//button[normalize-space(.)='Create' and @data-test='submit-button']")
    private WebElement createButton;

    public CreateIssue(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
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
