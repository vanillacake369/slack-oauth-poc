package com.poc.slack.global.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;

@Slf4j(topic = "WebClient Logger")
public final class WebClientLogger {

    /**
     * API 호출에 대한 로깅 처리
     * <p>
     * <STRONG>만약 테스트 시 log.info 로 처리하였다면 반드시 log.error 로 변경해줄 것</STRONG>
     * </p>
     */
    public static ExchangeFilterFunction getExchangeFilterFunction() {
        return (request, next) -> {
            log.info("Request: {} {}", request.method(), request.url());
            request.headers().forEach((name, values) ->
                values.forEach(value -> log.info("{}: {}", name, value))
            );
            return next.exchange(request)
                .doOnNext(response -> log.info("Response status: {}", response.statusCode()));
        };
    }
}
