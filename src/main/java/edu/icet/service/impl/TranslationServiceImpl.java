package edu.icet.service.impl;

import edu.icet.service.TranslationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;


import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class TranslationServiceImpl implements TranslationService {

    private final RestTemplate restTemplate;

    @Value("${api.translate.url}")
    private String apiURL;
    @Value("${api.translate.key}")
    private String apiKey;

    @Override
    public String translate(String text, String targetLanguage) {
        if ("en".equalsIgnoreCase(targetLanguage) || text == null || text.isBlank()) {
            return text;
        }

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("scraper-key", apiKey);

        UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromUriString(apiURL)
                .queryParam("text", text)
                .queryParam("target_lang", targetLanguage)
                .queryParam("source_lang", "auto");

        HttpEntity<String> httpEntity = new HttpEntity<>(httpHeaders);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    uriComponentsBuilder.toUriString(),
                    HttpMethod.GET,
                    httpEntity,
                    String.class
            );

            return response.getBody();

        } catch (Exception e) {
            return text;
        }
    }
}
