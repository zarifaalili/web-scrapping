package org.example.wikiapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WikiResponse {
    private String query;
    private Prediction prediction;
    private String summary;
    private List<String> keywords;

    // yeni
    private String imageUrl;
}
