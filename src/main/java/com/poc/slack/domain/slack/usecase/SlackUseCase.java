package com.poc.slack.domain.slack.usecase;

import com.poc.slack.domain.slack.api.dto.request.SlackOAuthCallbackRequest;
import com.poc.slack.domain.slack.api.dto.request.SlackOAuthRequest;
import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;

public interface SlackUseCase {
    
    /**
     * Slack OAuth 인증 요청 생성
     * @return OAuth 인증 요청 정보
     */
    SlackOAuthRequest createAuthorizationRequest();
    
    /**
     * 인증 코드를 액세스 토큰으로 교환
     * @param callbackRequest OAuth 콜백 요청 정보
     * @return OAuth 응답 정보
     */
    SlackOAuthResponse exchangeCodeForToken(SlackOAuthCallbackRequest callbackRequest);
}