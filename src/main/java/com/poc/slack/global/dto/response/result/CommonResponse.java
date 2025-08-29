package com.poc.slack.global.dto.response.result;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

public class CommonResponse {

    @Getter
    @Setter
    @SuperBuilder
    public abstract static class BaseTime {

        @Schema(description = "생성일자", example = "2023-10-30T06:55:16.812Z")
        private LocalDateTime createdAt;

        @Schema(description = "업데이트일자", example = "2023-10-30T06:55:16.812Z")
        private LocalDateTime updatedAt;
    }

}
