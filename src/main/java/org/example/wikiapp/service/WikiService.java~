package org.example.wikiapp.service;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class WikiService {

    public record WikiData(String summary, String imageUrl) {}

    public WikiData getArticleData(String topic) throws Exception {
        String title = URLEncoder.encode(topic, StandardCharsets.UTF_8);

        // prop=extracts%7Cpageimages  (| encode olunub)
        String url =
                "https://en.wikipedia.org/w/api.php" +
                        "?action=query" +
                        "&format=json" +
                        "&redirects=1" +
                        "&titles=" + title +
                        "&prop=extracts%7Cpageimages" +
                        "&exintro=1" +
                        "&explaintext=1" +
                        "&piprop=thumbnail" +
                        "&pithumbsize=500";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "WikiApp/1.0")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JSONObject json = new JSONObject(response.body());
        JSONObject pages = json.getJSONObject("query").getJSONObject("pages");
        String firstKey = pages.keys().next();
        JSONObject page = pages.getJSONObject(firstKey);

        String summary = page.optString("extract", "Məqalə tapılmadı.");
        String imageUrl = null;

        if (page.has("thumbnail")) {
            imageUrl = page.getJSONObject("thumbnail").optString("source", null);
        }

        return new WikiData(summary, imageUrl);
    }
}
