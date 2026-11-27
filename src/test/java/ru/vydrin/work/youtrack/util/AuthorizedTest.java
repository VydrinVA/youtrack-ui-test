package ru.vydrin.work.youtrack.util;

import org.junit.jupiter.api.BeforeEach;
import ru.vydrin.work.youtrack.components.common.LoginDialog;
import ru.vydrin.work.youtrack.pages.DashboardPage;

import java.util.Properties;

public class AuthorizedTest extends BaseTest {

    @BeforeEach
    void authenticate() {
        DashboardPage dashboardPage = new DashboardPage(driver);

        LoginDialog dialog = dashboardPage.sideMenu().openLoginDialog();

        Properties props = PropertiesManager.getTestProperties();

        dialog.login(
                props.getProperty("youtrack.login"),
                props.getProperty("youtrack.password")
        );

        dashboardPage.sideMenu().waitUntilAuthenticated(props.getProperty("youtrack.display_name"));
    }
}
