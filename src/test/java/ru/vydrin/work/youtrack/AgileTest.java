package ru.vydrin.work.youtrack;

import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.components.issue.CreateIssue;
import ru.vydrin.work.youtrack.pages.AgilePage;
import ru.vydrin.work.youtrack.pages.DashboardPage;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AgileTest extends BaseTest {

    @Test
    void shouldCreateNewCard() throws InterruptedException {
        String summary = "Autotest-" + UUID.randomUUID();

        DashboardPage dashboardPage = new DashboardPage(driver);

        AgilePage agilePage = dashboardPage.sideMenu().openAgilePage();

        CreateIssue createIssue = agilePage.createNewCard();

        createIssue.createIssue(summary);

        assertTrue(agilePage.hasCardWithSummary(summary));
    }
}
