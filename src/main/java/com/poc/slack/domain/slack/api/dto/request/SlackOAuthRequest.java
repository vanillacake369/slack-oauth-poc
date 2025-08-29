package com.poc.slack.domain.slack.api.dto.request;

import lombok.Builder;

@Builder
public record SlackOAuthRequest(
    String clientId,
    String scope,
    String redirectUri,
    String state
) {
    public String toAuthorizationUrl() {
        return String.format(
            "https://slack.com/oauth/v2/authorize?scope=%s&client_id=%s&redirect_uri=%s&state=%s",
            scope, clientId, redirectUri, state
        );
    }
}