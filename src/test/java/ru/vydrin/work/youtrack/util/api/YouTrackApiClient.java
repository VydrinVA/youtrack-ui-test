
package ru.vydrin.work.youtrack.util.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import ru.vydrin.work.youtrack.util.PropertiesManager;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Properties;

public class YouTrackApiClient {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    private final String baseUrl;
    private final String token;
    private final String projectId;

    public YouTrackApiClient(String baseUrl, String token, String projectId) {
        this.baseUrl = baseUrl.replaceAll("/+$", "");
        this.token = token;
        this.projectId = projectId;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        this.objectMapper = new ObjectMapper();
    }

    public static YouTrackApiClient fromProperties() {
        Properties props = PropertiesManager.getTestProperties();

        return new YouTrackApiClient(
                props.getProperty("youtrack.url"),
                props.getProperty("youtrack.token"),
                props.getProperty("youtrack.projectId")
        );
    }

    public TestIssue createIssue(String summary) {

        if (summary == null || summary.isBlank())
            throw new IllegalArgumentException("Summary не может быть пустым");

        ObjectNode body = objectMapper.createObjectNode();

        body.put("summary", summary);
        body.putObject("project").put("id", projectId);

        HttpRequest request = requestBuilder("/api/issues?fields=id,idReadable,summary")
                .POST(
                        HttpRequest.BodyPublishers.ofString(
                                body.toString(),
                                StandardCharsets.UTF_8
                        )
                )
                .build();

        HttpResponse<String> response = send(request);

        try {
            JsonNode json = objectMapper.readTree(response.body());

            String id = json.path("id").asText(null);
            String idReadable = json.path("idReadable").asText(null);
            String actualSummary = json.path("summary").asText(null);

            if (id == null || idReadable == null || actualSummary == null)
                throw new IllegalStateException("Неполный ответ YouTrack: " + response.body());


            return new TestIssue(id, idReadable, actualSummary);

        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Не удалось прочитать JSON-ответ YouTrack", e);
        }
    }

    public void deleteIssue(String issueId) {

        if (issueId == null || issueId.isBlank())
            throw new IllegalArgumentException("ID задачи не может быть пустым");

        String encodedId = URLEncoder.encode(issueId, StandardCharsets.UTF_8);

        HttpRequest request = requestBuilder("/api/issues/" + encodedId)
                .DELETE()
                .build();

        send(request);
    }

    private HttpRequest.Builder requestBuilder(String path) {
        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + path))
                .timeout(Duration.ofSeconds(20))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .header("Content-Type", "application/json");
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            int status = response.statusCode();

            if (status < 200 || status >= 300) {
                throw new IllegalStateException(
                        "YouTrack API: HTTP " + status
                                + "\nМетод: " + request.method()
                                + "\nURL: " + request.uri()
                                + "\nОтвет: " + response.body()
                );
            }

            return response;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("HTTP-запрос был прерван", e);
        } catch (IOException e) {
            throw new UncheckedIOException("Ошибка соединения с YouTrack", e);
        }
    }
}
