package ru.vydrin.work.youtrack.pages;

import org.openqa.selenium.WebDriver;
import ru.vydrin.work.youtrack.components.common.SideMenu;

public class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public SideMenu sideMenu() {
        return new SideMenu(driver);
    }
}
