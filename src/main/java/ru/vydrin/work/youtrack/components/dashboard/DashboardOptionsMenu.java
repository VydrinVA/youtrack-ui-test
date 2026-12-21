package ru.vydrin.work.youtrack.components.dashboard;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.common.WebComponent;

public class DashboardOptionsMenu extends WebComponent {

    @FindBy(xpath="//div[@role='grid' and @aria-label='Dropdown menu']")
    private WebElement container;

    @FindBy(xpath="//span[@title='Delete']")
    private WebElement deleteButton;

    public DashboardOptionsMenu(WebDriver driver) {
        super(driver);
    }

    public DeleteDashboardDialog deleteDashboard() {
        wait.until(
                ExpectedConditions.visibilityOf(container)
        );
        wait.until(
                ExpectedConditions.elementToBeClickable(deleteButton)
        ).click();

        return new DeleteDashboardDialog(driver);
    }
}
