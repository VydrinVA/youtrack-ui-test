package ru.vydrin.work.youtrack.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.vydrin.work.youtrack.components.dashboard.DashboardOptionsMenu;
import ru.vydrin.work.youtrack.components.dashboard.DeleteDashboardDialog;
import ru.vydrin.work.youtrack.components.dashboard.NewDashboardDialog;

public class DashboardPage extends BasePage {

    @FindBy(xpath="//button[normalize-space(.) = 'New dashboard']")
    private WebElement newDashboardButton;

    @FindBy(xpath="//div[@data-test='breadcrumbs-container']//span[@data-test='dashboard-name']")
    private WebElement dashboardName;

    @FindBy(xpath="//div[@data-test='breadcrumbs-container']" +
            "//div[@data-test='ring-dropdown dashboard-three-dots-menu']" +
            "//button[@aria-haspopup='true']")
    private WebElement dashboardOptionsButton;

    public DashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public NewDashboardDialog getNewDashboardDialog() {
        wait.until(
                ExpectedConditions.elementToBeClickable(newDashboardButton)
        ).click();

        return new NewDashboardDialog(driver);
    }

    public String getDashboardName() {
        return wait.until(
                ExpectedConditions.visibilityOf(dashboardName)
        ).getText().trim();
    }

    public void deleteCurrentDashboard() {
        wait.until(
                ExpectedConditions.elementToBeClickable(dashboardOptionsButton)
        ).click();

        DashboardOptionsMenu options = new DashboardOptionsMenu(driver);

        DeleteDashboardDialog dialog = options.deleteDashboard();

        dialog.confirm();
    }
}
