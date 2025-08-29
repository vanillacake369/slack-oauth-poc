package com.poc.slack.domain.slack.api;

import com.poc.slack.domain.slack.api.dto.request.SlackOAuthCallbackRequest;
import com.poc.slack.domain.slack.api.dto.request.SlackOAuthRequest;
import com.poc.slack.domain.slack.api.dto.response.SlackOAuthResponse;
import com.poc.slack.domain.slack.usecase.SlackUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@Slf4j
@Controller
@RequestMapping("/oauth/slack")
@RequiredArgsConstructor
public class SlackEndpoint {

    private final SlackUseCase slackUseCase;

    @GetMapping("/authorize")
    public RedirectView authorize() {
        SlackOAuthRequest authRequest = slackUseCase.createAuthorizationRequest();
        String authUrl = authRequest.toAuthorizationUrl();
        
        log.info("Slack OAuth 인증 요청 시작 - Redirect URL: {}", authUrl);
        
        return new RedirectView(authUrl);
    }

    @GetMapping("/callback")
    public String callback(
        @ModelAttribute SlackOAuthCallbackRequest callbackRequest,
        Model model
    ) {
        log.info("Slack OAuth 콜백 수신 - Code: {}, State: {}, Error: {}", 
            callbackRequest.code() != null ? "present" : "null", 
            callbackRequest.state(), 
            callbackRequest.error());

        if (callbackRequest.hasError()) {
            model.addAttribute("error", callbackRequest.error());
            model.addAttribute("errorMessage", getErrorMessage(callbackRequest.error()));
            return "slack/oauth-error";
        }

        SlackOAuthResponse oauthResponse = slackUseCase.exchangeCodeForToken(callbackRequest);
        
        if (oauthResponse.ok()) {
            model.addAttribute("response", oauthResponse);
            model.addAttribute("teamName", oauthResponse.team().name());
            model.addAttribute("botUserId", oauthResponse.botUserId());
            return "slack/oauth-success";
        } else {
            model.addAttribute("error", oauthResponse.error());
            model.addAttribute("errorMessage", getErrorMessage(oauthResponse.error()));
            return "slack/oauth-error";
        }
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("mockTypes", new String[]{"success", "denied", "invalid_client", "unknown_error"});
        return "slack/oauth-admin";
    }

    private String getErrorMessage(String error) {
        return switch (error) {
            case "access_denied" -> "사용자가 권한 요청을 거부했습니다.";
            case "invalid_client" -> "클라이언트 정보가 올바르지 않습니다.";
            case "invalid_code" -> "인증 코드가 유효하지 않습니다.";
            case "expired_code" -> "인증 코드가 만료되었습니다.";
            default -> "알 수 없는 오류가 발생했습니다: " + error;
        };
    }
}