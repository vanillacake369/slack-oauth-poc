package com.poc.slack.domain.slack.infra.client;

import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;

public interface SlackApiClient {
    
    /**
     * Slack OAuth API를 통해 인증 코드를 액세스 토큰으로 교환
     * @param code OAuth 인증 코드
     * @param clientId Slack 클라이언트 ID
     * @param clientSecret Slack 클라이언트 시크릿
     * @return Slack OAuth 응답
     */
    SlackOAuthResponse exchangeCodeForToken(String code, String clientId, String clientSecret);
}