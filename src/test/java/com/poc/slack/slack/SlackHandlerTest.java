package com.poc.slack.slack;

import com.poc.slack.domain.slack.infra.SlackHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SlackHandlerTest {

    @Autowired
    private SlackHandler slackHandler;

    @Test
    @DisplayName("슬랙 채널 메시지 전송 성공")
//    @Disabled("실제로 Slack Channel 에 메시지를 전송하므로 유의해야합니다.")
    void 슬랙채널메시지전송성공() {
        // GIVEN
        String channelAddress = "#bot-testspace";
        String message = "안녕하세요. 이건 테스트입니다.";

        // WHEN
        slackHandler.sendSlackMessage(message, channelAddress);

        // THEN
    }

}