package com.poc.slack.domain.slack.infra;

import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;
import com.poc.slack.domain.slack.infra.client.SlackApiClient;
import com.poc.slack.global.annotation.Infra;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
@Infra
@RequiredArgsConstructor
public class SlackInfraImpl implements SlackInfra {

    private final SlackApiClient slackApiClient;

    @Value("${slack.oauth.client-id}")
    private String clientId;

    @Value("${slack.oauth.client-secret}")
    private String clientSecret;

    @Override
    public SlackOAuthResponse exchangeCodeForToken(String code) {
        try {
            return slackApiClient.exchangeCodeForToken(code, clientId, clientSecret);
        } catch (Exception e) {
            log.error("Slack OAuth 토큰 교환 중 오류 발생", e);
            return SlackOAuthResponse.builder()
                .ok(false)
                .error("Token exchange failed: " + e.getMessage())
                .build();
        }
    }
}