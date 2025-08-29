package com.poc.slack.domain.slack.infra;

import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;

public interface SlackInfra {
    
    /**
     * Slack API를 통해 인증 코드를 액세스 토큰으로 교환
     * @param code OAuth 인증 코드
     * @return Slack OAuth 응답
     */
    SlackOAuthResponse exchangeCodeForToken(String code);
}