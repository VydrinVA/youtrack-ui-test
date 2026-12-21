package ru.vydrin.work.youtrack.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.issue.CreateIssue;

public class AgilePage extends BasePage {

    @FindBy(xpath = "//button[@data-test='New card']")
    private WebElement newCardButton;

    @FindBy(xpath = "//tbody[@data-test='yt-agile-board-swimlane__orphan']")
    private WebElement uncategorizedCards;

    public AgilePage(WebDriver driver) {
        super(driver);
    }

    public CreateIssue createNewCard() {
        wait.until(
                ExpectedConditions.elementToBeClickable(newCardButton)
        ).click();

        return new CreateIssue(driver);
    }

    public boolean hasCardWithSummary(String summary) {
        return wait.until(
                d ->
                uncategorizedCards.findElements(By.xpath(".//div[@class='yt-agile-card__summary']/span[2]"))
                .stream()
                .anyMatch(e -> e.getText().trim().equals(summary)));
    }
}
