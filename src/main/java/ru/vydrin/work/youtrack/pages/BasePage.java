package ru.vydrin.work.youtrack.pages;

import org.openqa.selenium.WebDriver;
import ru.vydrin.work.youtrack.components.common.WebComponent;
import ru.vydrin.work.youtrack.components.common.SideMenu;

public class BasePage extends WebComponent {

    protected BasePage(WebDriver driver) {
        super(driver);
    }

    public SideMenu sideMenu() {
        return new SideMenu(driver);
    }
}
