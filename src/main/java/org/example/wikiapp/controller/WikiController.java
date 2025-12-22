package org.example.wikiapp.controller;

import org.example.wikiapp.dto.Prediction;
import org.example.wikiapp.dto.WikiResponse;
import org.example.wikiapp.service.KeywordService;
import org.example.wikiapp.service.TextClassifierService;
import org.example.wikiapp.service.WikiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wiki")
@CrossOrigin(origins = "*") // UI-ni 63342-dən açsan da işləsin deyə
public class WikiController {

    private final WikiService wikiService;
    private final TextClassifierService classifierService;
    private final KeywordService keywordService;

    public WikiController(WikiService wikiService,
                          TextClassifierService classifierService,
                          KeywordService keywordService) {
        this.wikiService = wikiService;
        this.classifierService = classifierService;
        this.keywordService = keywordService;
    }

    @GetMapping
    public WikiResponse getWikiArticle(@RequestParam String query) {
        try {
            WikiService.WikiData data = wikiService.getArticleData(query);

            Prediction prediction = classifierService.predict(data.summary());
            List<String> keywords = keywordService.extractTopKeywords(data.summary(), 6);

            return new WikiResponse(query, prediction, data.summary(), keywords, data.imageUrl());
        } catch (Exception e) {
            return new WikiResponse(
                    query,
                    new Prediction("ERROR", 0.0),
                    "Xəta baş verdi: " + e.getMessage(),
                    List.of(),
                    null
            );
        }
    }
}
