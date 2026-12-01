
package org.example;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class WikipediaClient {

    private static final String API_URL =
            "https://ru.wikipedia.org/w/api.php";

    private final HttpClient client;

    public WikipediaClient() {
        client = HttpClient.newHttpClient();
    }

    public String search(String query)
            throws IOException, InterruptedException {

        String encodedQuery = URLEncoder.encode(
                query, StandardCharsets.UTF_8
        );

        String url = API_URL
                + "?action=query"
                + "&list=search"
                + "&utf8=1"
                + "&format=json"
                + "&srlimit=10"
                + "&srsearch=" + encodedQuery;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "WikipediaSearch/1.0")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Ошибка сервера. Код: " + response.statusCode()
            );
        }

        return response.body();
    }
}
