package ru.vydrin.work.youtrack.tests.api;

import org.junit.jupiter.api.Test;
import ru.vydrin.work.youtrack.util.api.TestIssue;
import ru.vydrin.work.youtrack.util.api.YouTrackApiClient;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class YouTrackApiClientTest {

    @Test
    void shouldCreateAndDeleteIssueViaApi() {
        YouTrackApiClient api = YouTrackApiClient.fromProperties();

        String summary = "API-Test-" + UUID.randomUUID();

        TestIssue issue = api.createIssue(summary);

        try {
            System.out.println("Создана задача: " + issue.idReadable());

            assertAll(
                    () -> assertNotNull(issue.id()),
                    () -> assertTrue(
                            issue.idReadable().matches("DEMO-\\d+")
                    ),
                    () -> assertEquals(
                            summary,
                            issue.summary()
                    )
            );

        } finally {
            api.deleteIssue(issue.id());

            System.out.println("Удалена задача: " + issue.idReadable());
        }
    }
}