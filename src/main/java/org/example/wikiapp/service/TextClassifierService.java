package org.example.wikiapp.service;

import org.example.wikiapp.dto.Prediction;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class TextClassifierService {

    private static final Map<String, String[]> LABEL_KEYWORDS = Map.of(
            "GEOGRAPHY", new String[]{"mountain","range","peak","summit","valley","river","landform","altitude","elevation","volcano"},
            "TECH",      new String[]{"software","computer","algorithm","network","database","programming","java","ai","machine learning"},
            "HISTORY",   new String[]{"empire","war","revolution","century","king","dynasty","battle"},
            "BIOLOGY",   new String[]{"species","organism","gene","protein","cell","evolution"},
            "SPORT",     new String[]{"championship","team","league","player","match","tournament"}
    );

    public Prediction predict(String text) {
        if (text == null || text.isBlank()) return new Prediction("UNKNOWN", 0.0);

        String lower = text.toLowerCase();

        String bestLabel = "UNKNOWN";
        int bestScore = 0;

        for (var entry : LABEL_KEYWORDS.entrySet()) {
            int score = 0;
            for (String kw : entry.getValue()) {
                if (lower.contains(kw)) score++;
            }
            if (score > bestScore) {
                bestScore = score;
                bestLabel = entry.getKey();
            }
        }

        double confidence = bestScore == 0 ? 0.30 : Math.min(0.95, 0.55 + bestScore * 0.10);
        return new Prediction(bestLabel, confidence);
    }
}
