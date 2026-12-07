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

    @FindBy(xpath="//tbody[@data-test='ring-table-body']")
    private WebElement issuesTable;

    @FindBy(xpath="//a[@href='newIssue']")
    private WebElement newIssueButton;

    public IssuesPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver, this);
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

    public IssueDetails getIssueById(String id) {
        driver.get("http://localhost:8888/issue/%s".formatted(id));

        return IssueDetails.byLink(driver);
    }
}
