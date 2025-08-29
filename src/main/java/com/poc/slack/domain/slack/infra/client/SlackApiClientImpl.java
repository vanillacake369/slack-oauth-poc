package com.poc.slack.domain.slack.infra.client;

import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

@Component
@RequiredArgsConstructor
@Slf4j
public class SlackApiClientImpl implements SlackApiClient {

    private final WebClient webClient;

    private static final String SLACK_API_BASE_URL = "https://slack.com/api";

    @Override
    public SlackOAuthResponse exchangeCodeForToken(String code, String clientId, String clientSecret) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("code", code);
        formData.add("client_id", clientId);
        formData.add("client_secret", clientSecret);

        return webClient
            .mutate()
            .baseUrl(SLACK_API_BASE_URL)
            .build()
            .post()
            .uri("/oauth.v2.access")
            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
            .body(BodyInserters.fromFormData(formData))
            .retrieve()
            .bodyToMono(SlackOAuthResponse.class)
            .timeout(Duration.ofSeconds(10))
            .retry(3)
            .publishOn(Schedulers.boundedElastic())
            .block();
    }
}