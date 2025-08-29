package com.poc.slack.global.client;

import com.poc.slack.global.exception.CustomException;
import com.poc.slack.global.exception.ErrorCode;
import java.util.function.Function;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.ClientResponse;
import reactor.core.publisher.Mono;


@Slf4j(topic = "WebClient Error")
public final class WebClientErrorHandler {

    /**
     * API 에러에 대해 로깅 & 커스텀예외처리
     */
    public static Function<ClientResponse, Mono<? extends Throwable>> handleError() {
        return clientResponse -> {
            // 401 Unauthorized 에러
            HttpStatusCode statusCode = clientResponse.statusCode();
            if (statusCode.isSameCodeAs(HttpStatus.UNAUTHORIZED)) {
                return clientResponse.bodyToMono(String.class)
                    .flatMap(errorMessage -> {
                        log.error("[Auth 에러] 에러내용 : {}", errorMessage);
                        return Mono.error(new CustomException(ErrorCode.UNAUTHORIZED, statusCode.toString().concat(errorMessage)));
                    });
            }
            // 이외 에러
            if (statusCode.isError()) {
                return clientResponse.bodyToMono(String.class)
                    .doOnNext(errorMessage -> {
                        log.error("[WebClient 에러] 에러코드 : {}", statusCode);
                        log.error("[WebClient 에러] 에러내용 : {}", errorMessage);
                    })
                    .then(clientResponse
                        .createException()
                        .flatMap(originalException -> Mono.error(
                                new CustomException(ErrorCode.WEB_CLIENT_ERROR, originalException)
                            )
                        )
                    );
            }
            return clientResponse.createException().flatMap(Mono::error);
        };
    }
}
