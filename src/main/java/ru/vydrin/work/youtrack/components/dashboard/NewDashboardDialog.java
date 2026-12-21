package ru.vydrin.work.youtrack.components.dashboard;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class NewDashboardDialog extends WebComponent {

    @FindBy(xpath="//div[@role='dialog']")
    private WebElement container;

    @FindBy(xpath="//input[@aria-label='Name']")
    private WebElement nameArea;

    @FindBy(xpath="//button[@data-test='create-button']")
    private WebElement createButton;

    public NewDashboardDialog(WebDriver driver) {
        super(driver);
    }

    public void createNewDashboard(String dashboardName) {
        wait.until(
                ExpectedConditions.visibilityOf(container)
        );

        wait.until(
                ExpectedConditions.visibilityOf(nameArea)
        ).sendKeys(dashboardName);

        wait.until(
                ExpectedConditions.elementToBeClickable(createButton)
        ).click();
    }
}
