package org.example.wikiapp.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class KeywordService {

    private static final Pattern NON_LETTER = Pattern.compile("[^a-zA-Z]+");

    private static final Set<String> STOP = Set.of(
            "the","a","an","and","or","of","to","in","is","are","was","were","as","by","for","with","on","at","from",
            "it","this","that","these","those","be","been","being","also"
    );

    public List<String> extractTopKeywords(String text, int topN) {
        if (text == null) return List.of();

        Map<String, Integer> freq = new HashMap<>();

        for (String token : text.toLowerCase().split("\\s+")) {
            token = NON_LETTER.matcher(token).replaceAll("").trim();
            if (token.length() < 4) continue;
            if (STOP.contains(token)) continue;
            freq.merge(token, 1, Integer::sum);
        }

        return freq.entrySet().stream()
                .sorted((a,b) -> b.getValue().compareTo(a.getValue()))
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
