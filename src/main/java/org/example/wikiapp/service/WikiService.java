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

    public String getArticleSummary(String topic) throws Exception {
        String formatted = URLEncoder.encode(topic, StandardCharsets.UTF_8);

        String url = "https://en.wikipedia.org/w/api.php?action=query&prop=extracts&exintro&redirects=1&titles="
                + formatted + "&format=json";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());

        JSONObject json = new JSONObject(response.body());
        JSONObject pages = json.getJSONObject("query").getJSONObject("pages");
        String firstKey = pages.keys().next();

        String htmlExtract = pages.getJSONObject(firstKey).optString("extract", "Məqalə tapılmadı.");
        String textOnly = org.jsoup.Jsoup.parse(htmlExtract).text();
        return textOnly;

    }
}
