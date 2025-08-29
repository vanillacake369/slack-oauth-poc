package com.poc.slack.domain.slack.infra;

import com.poc.slack.global.annotation.Infra;
import com.slack.api.Slack;
import com.slack.api.methods.MethodsClient;
import com.slack.api.methods.SlackApiException;
import com.slack.api.methods.request.auth.AuthTestRequest;
import com.slack.api.methods.request.chat.ChatPostMessageRequest;
import com.slack.api.webhook.Payload;
import com.slack.api.webhook.WebhookResponse;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;

// POC 로 진행하는 Slack SDK 통합 핸들러
// 추후 여러 class 로 분리될 가능성 있음
@Slf4j
@Infra
public class SlackHandler {

    @Value(value = "${slack.token}")
    String slackToken;

    public void sendSlackMessage(String message, String channel){
        sendSlackMessage(message, channel, slackToken);
    }

    public void sendSlackMessage(String message, String channel, String token){
        try{
            MethodsClient methods = Slack.getInstance().methods(token);

            ChatPostMessageRequest request = ChatPostMessageRequest.builder()
                .channel(channel)
                .text(message)
                .build();

            methods.chatPostMessage(request);

            log.info("Slack " + channel + " 에 메시지 보냄");
        } catch (SlackApiException | IOException e) {
            log.error(e.getMessage());
        }
    }

    public void sendWebhookMessage(String webhookUrl, String message) {
        sendWebhookMessage(webhookUrl, message, null);
    }

    public void sendWebhookMessage(String webhookUrl, String message, String channel) {
        try {
            Payload.PayloadBuilder payloadBuilder = Payload.builder().text(message);
            
            if (channel != null && !channel.isEmpty()) {
                payloadBuilder.channel(channel);
            }
            
            Payload payload = payloadBuilder.build();
            
            WebhookResponse response = Slack.getInstance().send(webhookUrl, payload);
            
            if (response.getCode() == 200) {
                log.info("Slack 웹훅 메시지 전송 성공 - Channel: {}", channel);
            } else {
                log.error("Slack 웹훅 메시지 전송 실패 - Code: {}, Body: {}", 
                    response.getCode(), response.getBody());
            }
        } catch (IOException e) {
            log.error("Slack 웹훅 메시지 전송 중 오류 발생", e);
        }
    }

    public boolean testToken(String token) {
        try {
            MethodsClient methods = Slack.getInstance().methods(token);
            AuthTestRequest request = AuthTestRequest.builder().build();
            var response = methods.authTest(request);
            
            if (response.isOk()) {
                log.info("토큰 검증 성공 - Team: {}, User: {}", response.getTeam(), response.getUser());
                return true;
            } else {
                log.warn("토큰 검증 실패 - Error: {}", response.getError());
                return false;
            }
        } catch (Exception e) {
            log.error("토큰 검증 중 오류 발생", e);
            return false;
        }
    }
}