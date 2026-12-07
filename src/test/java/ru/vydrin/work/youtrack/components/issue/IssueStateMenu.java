package ru.vydrin.work.youtrack.components.issue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class IssueStateMenu extends WebComponent {

    @FindBy(xpath="//div[@data-test='ring-popup' and @data-test-shown='true']")
    private WebElement popup;

    @FindBy(xpath="//span[@data-test='ring-list-item-label' and normalize-space(.)='To do']/ancestor::button[1]")
    private WebElement toDoButton;

    @FindBy(xpath="//span[@data-test='ring-list-item-label' and normalize-space(.)='In Progress']/ancestor::button[1]")
    private WebElement inProgressButton;

    @FindBy(xpath="//span[@data-test='ring-list-item-label' and normalize-space(.)='Done']/ancestor::button[1]")
    private WebElement doneButton;

    public IssueStateMenu(WebDriver driver) {
        super(driver);

        PageFactory.initElements(driver, this);

        wait.until(ExpectedConditions.visibilityOf(popup));
    }

    public void changeStateToToDo() {
        wait.until(ExpectedConditions.elementToBeClickable(toDoButton))
                .click();
    }

    public void changeStateToInProgress() {
        wait.until(ExpectedConditions.elementToBeClickable(inProgressButton))
                .click();
    }

    public void changeStateToDone() {
        wait.until(ExpectedConditions.elementToBeClickable(doneButton))
                .click();
    }
}