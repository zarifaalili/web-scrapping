package org.example.wikiapp.controller;

import org.example.wikiapp.service.WikiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wiki")
public class WikiController {

    private final WikiService wikiService;

    public WikiController(WikiService wikiService) {
        this.wikiService = wikiService;
    }

    @GetMapping
    public String getWikiArticle(@RequestParam String query) {
        try {
            return wikiService.getArticleSummary(query);
        } catch (Exception e) {
            return "Xəta baş verdi: " + e.getMessage();
        }
    }
}
