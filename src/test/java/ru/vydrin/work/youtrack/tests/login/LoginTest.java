package ru.vydrin.work.youtrack.tests.login;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.vydrin.work.youtrack.components.common.LoginDialog;
import ru.vydrin.work.youtrack.components.common.SideMenu;
import ru.vydrin.work.youtrack.components.common.UserMenu;
import ru.vydrin.work.youtrack.pages.DashboardPage;
import ru.vydrin.work.youtrack.util.BaseTest;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    void loginWithValidCredentials() {
        Properties props = PropertiesManager.getTestProperties();

        driver.get(props.getProperty("youtrack.url"));

        DashboardPage dashboardPage = new DashboardPage(driver);

        LoginDialog loginDialog = dashboardPage.sideMenu().openLoginDialog();

        loginDialog.login(
                props.getProperty("youtrack.login"),
                props.getProperty("youtrack.password")
        );

        SideMenu sideMenu = dashboardPage.sideMenu();

        sideMenu.waitUntilAuthenticated(props.getProperty("youtrack.display_name"));

        UserMenu userMenu = sideMenu.openUserMenu(props.getProperty("youtrack.display_name"));

        assertTrue(
                userMenu.isLogoutAvailable()
        );
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/incorrect-login-data.csv", numLinesToSkip = 1)
    void loginWithInvalidCredentials(String login, String password) {
        Properties props = PropertiesManager.getTestProperties();

        driver.get(props.getProperty("youtrack.url"));

        DashboardPage dashboard = new DashboardPage(driver);

        LoginDialog loginDialog = dashboard.sideMenu().openLoginDialog();

        loginDialog.login(login, password);

        assertThat(loginDialog.getErrorMessage())
                .isEqualTo("Incorrect username or password.");
    }
}
