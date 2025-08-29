package com.poc.slack.domain.slack.usecase;

import com.poc.slack.domain.slack.api.dto.request.SlackOAuthCallbackRequest;
import com.poc.slack.domain.slack.api.dto.request.SlackOAuthRequest;
import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;
import com.poc.slack.domain.slack.infra.SlackInfra;
import com.poc.slack.global.annotation.UseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;

import java.util.UUID;

@Slf4j
@UseCase
@RequiredArgsConstructor
public class SlackUseCaseImpl implements SlackUseCase {

    private final SlackInfra slackInfra;

    @Value("${slack.oauth.client-id}")
    private String clientId;

    @Value("${slack.oauth.scope}")
    private String scope;

    @Value("${slack.oauth.redirect-uri}")
    private String redirectUri;

    @Override
    public SlackOAuthRequest createAuthorizationRequest() {
        String state = generateState();
        return SlackOAuthRequest.builder()
            .clientId(clientId)
            .scope(scope)
            .redirectUri(redirectUri)
            .state(state)
            .build();
    }

    @Override
    public SlackOAuthResponse exchangeCodeForToken(SlackOAuthCallbackRequest callbackRequest) {
        if (!callbackRequest.isValid()) {
            return SlackOAuthResponse.builder()
                .ok(false)
                .error("Invalid callback request: " + callbackRequest.error())
                .build();
        }

        SlackOAuthResponse response = slackInfra.exchangeCodeForToken(callbackRequest.code());
        
        if (response.ok()) {
            log.info("Slack OAuth 토큰 교환 성공 - Team: {}, BotUserId: {}", 
                response.team().name(), response.botUserId());
        } else {
            log.error("Slack OAuth 토큰 교환 실패 - Error: {}", response.error());
        }
        
        return response;
    }

    private String generateState() {
        return UUID.randomUUID().toString();
    }
}