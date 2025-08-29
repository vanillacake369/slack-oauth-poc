package com.poc.slack.domain.slack.api.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record SlackOAuthResponse(
    boolean ok,
    @JsonProperty("access_token") String accessToken,
    @JsonProperty("token_type") String tokenType,
    String scope,
    @JsonProperty("bot_user_id") String botUserId,
    @JsonProperty("app_id") String appId,
    Team team,
    Enterprise enterprise,
    @JsonProperty("incoming_webhook") IncomingWebhook incomingWebhook,
    @JsonProperty("authed_user") AuthedUser authedUser,
    @JsonProperty("is_enterprise_install") Boolean isEnterpriseInstall,
    @JsonProperty("expires_in") Integer expiresIn,
    @JsonProperty("refresh_token") String refreshToken,
    String error
) {
    @Builder
    public record Team(
        String id,
        String name
    ) {}
    
    @Builder
    public record Enterprise(
        String id,
        String name
    ) {}
    
    @Builder
    public record IncomingWebhook(
        String channel,
        @JsonProperty("channel_id") String channelId,
        @JsonProperty("configuration_url") String configurationUrl,
        String url
    ) {}
    
    @Builder
    public record AuthedUser(
        String id,
        String scope,
        @JsonProperty("access_token") String accessToken,
        @JsonProperty("token_type") String tokenType
    ) {}
}