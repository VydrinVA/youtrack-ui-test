package ru.vydrin.work.youtrack.tests.issues;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.util.api.TestIssue;
import ru.vydrin.work.youtrack.util.api.YouTrackApiClient;
import ru.vydrin.work.youtrack.components.issue.IssueDetails;
import ru.vydrin.work.youtrack.components.issue.IssueStateMenu;
import ru.vydrin.work.youtrack.pages.DashboardPage;
import ru.vydrin.work.youtrack.pages.IssuesPage;
import ru.vydrin.work.youtrack.util.AuthorizedTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class IssueEditingTest extends AuthorizedTest {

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
