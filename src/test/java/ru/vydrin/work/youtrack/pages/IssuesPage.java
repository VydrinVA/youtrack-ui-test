package ru.vydrin.work.youtrack.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.vydrin.work.youtrack.components.issue.CreateIssue;
import ru.vydrin.work.youtrack.components.issue.IssueDetails;

import java.time.Duration;
import java.util.List;

public class IssuesPage extends BasePage {

    private final WebDriverWait wait;

    @FindBy(xpath="//tbody[@data-test='ring-table-body']")
    private WebElement issuesTable;

    @FindBy(xpath="//a[@href='newIssue']")
    private WebElement newIssueButton;

    private final By issueLinks = By.cssSelector(
            "tbody[data-test='ring-table-body'] " +
                    "tr[data-test^='ring-table-row'] a"
    );

    public IssuesPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    public CreateIssue createIssue() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.elementToBeClickable(newIssueButton)
        ).click();

        return new CreateIssue(driver);
    }

    public IssueDetails getIssueDetails(int numberOfIssue) {
        wait.until(driver -> {
            List<WebElement> rows =
                    issuesTable.findElements(By.xpath("./tr"));

            if (rows.size() - 1 < numberOfIssue) {
                return null;
            }

            WebElement row = rows.get(numberOfIssue);

            return row.isDisplayed() && row.isEnabled()
                    ? row
                    : null;
        }).click();

        return IssueDetails.fromIssuesTable(driver);
    }
}
