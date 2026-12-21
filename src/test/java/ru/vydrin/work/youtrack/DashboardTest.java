package ru.vydrin.work.youtrack;


import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.components.dashboard.NewDashboardDialog;
import ru.vydrin.work.youtrack.pages.DashboardPage;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DashboardTest extends BaseTest {

    @Test
    void shouldCreateDashboard() {
        String dashboardName = "Autotest-" + UUID.randomUUID();

        DashboardPage dashboardPage = new DashboardPage(driver);

        boolean isCreated = false;
        try {

            NewDashboardDialog dialog = dashboardPage.getNewDashboardDialog();

            dialog.createNewDashboard(dashboardName);

            isCreated = true;

            assertEquals(dashboardName, dashboardPage.getDashboardName());
        } finally {
            if (isCreated)
                dashboardPage.deleteCurrentDashboard();
        }
    }
}
