package com.poc.slack.global.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
@Slf4j(topic = "WebClientConfig Logger")
public class WebClientConfig {

    @Bean
    public WebClient generateYoutubeDataClient(WebClient.Builder builder){
        return builder
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            // 에러 핸들러
            .defaultStatusHandler(HttpStatusCode::isError, WebClientErrorHandler.handleError())
            // API 호출 로깅
            .filter(WebClientLogger.getExchangeFilterFunction())
            // 메모리 사이즈 : UNLIMITED
            .exchangeStrategies(ExchangeStrategies
                .builder()
                .codecs(codecs -> codecs
                    .defaultCodecs()
                    .maxInMemorySize(-1))
                .build())
            .build();
    }
}
