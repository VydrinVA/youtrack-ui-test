package ru.vydrin.work.youtrack.components.dashboard;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class DeleteDashboardDialog extends WebComponent {

    @FindBy(xpath="//div[@aria-label='Delete dashboard?']")
    private WebElement container;

    @FindBy(xpath="//button[@data-test='confirm-ok-button']")
    private WebElement confirmButton;

    public DeleteDashboardDialog(WebDriver driver) {
        super(driver);
    }

    public void confirm() {
        wait.until(
                ExpectedConditions.visibilityOf(container)
        );
        wait.until(
                ExpectedConditions.elementToBeClickable(confirmButton)
        ).click();
    }
}
