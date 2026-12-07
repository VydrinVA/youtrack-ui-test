package ru.vydrin.work.youtrack.tests.issues;

import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.components.issue.CreateIssue;
import ru.vydrin.work.youtrack.components.issue.IssueDetails;
import ru.vydrin.work.youtrack.pages.DashboardPage;
import ru.vydrin.work.youtrack.pages.IssuesPage;
import ru.vydrin.work.youtrack.util.AuthorizedTest;
import ru.vydrin.work.youtrack.util.api.YouTrackApiClient;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class IssueCreatingTest extends AuthorizedTest {

    @Test
    void shouldCreateIssue() {
        String expectedSummary = "Autotest-" + UUID.randomUUID();

        DashboardPage dashboard = new DashboardPage(driver);

        IssuesPage issues = dashboard.sideMenu().openIssuePage();

        CreateIssue createIssue = issues.createIssue();

        IssueDetails details = createIssue.createIssue(expectedSummary);

        assertAll(
                "Проверка созданной задачи",

                () -> assertEquals(
                        expectedSummary,
                        details.getSummary()
                ),

                () -> assertTrue(
                        details.getIssueId().matches("DEMO-\\d+"),
                        "Некорректный идентификатор"
                )
        );

        YouTrackApiClient.fromProperties().deleteIssue(details.getIssueId());
    }
}
