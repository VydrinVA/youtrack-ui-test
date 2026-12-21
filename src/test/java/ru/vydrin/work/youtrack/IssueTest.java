package ru.vydrin.work.youtrack;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.components.common.LoginDialog;
import ru.vydrin.work.youtrack.components.issue.CreateIssue;
import ru.vydrin.work.youtrack.components.issue.IssueDetails;
import ru.vydrin.work.youtrack.components.issue.IssueStateMenu;
import ru.vydrin.work.youtrack.pages.DashboardPage;
import ru.vydrin.work.youtrack.pages.IssuesPage;
import ru.vydrin.work.youtrack.util.PropertiesManager;
import ru.vydrin.work.youtrack.api.TestIssue;
import ru.vydrin.work.youtrack.api.YouTrackApiClient;

import java.util.Properties;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class IssueTest extends BaseTest {

    @Nested
    class IssueCreatingTest {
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

    @Nested
    class IssueEditingTest {
        private YouTrackApiClient api;

        private TestIssue testIssue;

        @BeforeEach
        void prepareIssue() {
            api = YouTrackApiClient.fromProperties();

            String summary = "Autotest-" + UUID.randomUUID();

            testIssue = api.createIssue(summary);
        }

        @Test
        public void shouldEditIssueSummary() {
            DashboardPage dashboardPage = new DashboardPage(driver);

            IssuesPage issuesPage = dashboardPage.sideMenu().openIssuePage();

            IssueDetails issueDetails = issuesPage.getIssueById(testIssue.idReadable());

            String newSummary = "Autotest-" + UUID.randomUUID();

            issueDetails.setSummary(newSummary);

            assertEquals(newSummary, issueDetails.getSummary());
        }

        @Test
        public void shouldEditIssueState() {
            DashboardPage dashboardPage = new DashboardPage(driver);

            IssuesPage issuesPage = dashboardPage.sideMenu().openIssuePage();

            IssueDetails issueDetails = issuesPage.getIssueById(testIssue.idReadable());

            IssueStateMenu issueStateMenu = issueDetails.getIssueStateMenu();

            issueStateMenu.changeStateToInProgress();

            assertEquals("In Progress", issueDetails.getState());

            issueStateMenu = issueDetails.getIssueStateMenu();

            issueStateMenu.changeStateToDone();

            assertEquals("Done", issueDetails.getState());

            issueStateMenu = issueDetails.getIssueStateMenu();

            issueStateMenu.changeStateToToDo();

            assertEquals("To do", issueDetails.getState());
        }

        @AfterEach
        void cleanUp() {
            if (testIssue != null) {
                api.deleteIssue(testIssue.id());
            }
        }
    }
}
