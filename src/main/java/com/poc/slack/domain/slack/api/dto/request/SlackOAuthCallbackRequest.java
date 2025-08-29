package com.poc.slack.domain.slack.api.dto.request;

import lombok.Builder;

@Builder
public record SlackOAuthCallbackRequest(
    String code,
    String state,
    String error
) {
    public boolean hasError() {
        return error != null && !error.isEmpty();
    }
    
    public boolean isValid() {
        return code != null && !code.isEmpty() && !hasError();
    }
}