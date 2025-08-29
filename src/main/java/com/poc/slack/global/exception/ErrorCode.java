package com.poc.slack.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorCode {

    /**
     * 에러코드 규약
     * HTTP Status Code는 에러에 가장 유사한 코드를 부여한다.(Swagger에서 구분하여 Response Example로 출력된다.)
     * 사용자정의 에러코드는 음수를 사용한다.
     * 사용자정의 에러코드는 중복되지 않게 배정한다.
     * 사용자정의 에러코드는 각 카테고리 별로 100단위씩 끊어서 배정한다. 단, Common 카테고리는 -100 단위를 고정으로 가져간다.
     */


    /**
     * 401 : 미승인 403 : 권한의 문제가 있을때 406 : 객체가 조회되지 않을 때 409 : 현재 데이터와 값이 충돌날 때(ex. 아이디 중복) 412 : 파라미터 값이 뭔가 누락됐거나 잘못 왔을 때 422 : 파라미터 문법 오류 424 : 뭔가 단계가
     * 꼬였을때, 1번안하고 2번하고 그런경우
     */

    //Common
    SERVER_UNTRACKED_ERROR(-100, "미등록 서버 에러입니다. 서버 팀에 연락주세요.", 500),
    OBJECT_NOT_FOUND(-101, "조회된 객체가 없습니다.", 404),
    INVALID_PARAMETER(-102, "잘못된 파라미터입니다.", 422),
    PARAMETER_VALIDATION_ERROR(-103, "파라미터 검증 에러입니다.", 422),
    PARAMETER_GRAMMAR_ERROR(-104, "파라미터 문법 에러입니다.", 422),
    INVALID_ORDER_PARAMETER(-105, "잘못된 정렬 조건 파라미터입니다.", 422),
    INVALID_TYPE_PARAMETER(-106, "잘못된 타입 파라미터입니다.", 422),
    OBJECT_DELETE_ERROR(-107, "객체 삭제 에러입니다.", 422),
    NOT_FOUND_PATH(-108, "존재하지 않는 API 경로입니다.", 404),
    ERROR_FIREBASE_KEY_NOT_FOUND(-109, "파이어베이스 서비스 키에 대한 json 을 찾지 못 했습니다.", 422),
    ERROR_GOOGLE_CREDENTIAL(-110, "구글 크레덴셜 생성 에러가 발생하였습니다.", 422),
    ERROR_MTONET(-111, "안심번호 서비스 에러가 발생했습니다.", 422),
    EXCEL_EXPORT_FAIL(-112, "엑셀 추출 중 에러가 발생했습니다.", 422),
    CONTENT_TYPE_NOT_VALID(-113, "지원하지 않는 ContentType 입니다.", 400),
    INVALID_INPUT(-114, "유효하지 않는 형식의 입력값입니다.", 400),
    INVALID_REQUEST(-115, "유효하지 않는 형식의 입력값입니다.", 400),
    JSON_PROCESSING_ERROR(-116, "JSON 처리 중 문제가 발생했습니다.", 500),
    WEB_CLIENT_ERROR(-117, "외부 API 에러가 발생했습니다.", 500),

    //Auth
    UNAUTHORIZED(-200, "인증 자격이 없습니다.", 401),
    FORBIDDEN(-201, "권한이 없습니다.", 403),
    JWT_ERROR_TOKEN(-202, "잘못된 토큰입니다.", 401),
    JWT_EXPIRE_TOKEN(-203, "만료된 토큰입니다.", 401),
    AUTHORIZED_ERROR(-204, "인증 과정 중 에러가 발생했습니다.", 500),
    JWT_EXPIRE_REFRESH_TOKEN(-205, "관리하고 있지 않은 리프레시 토큰입니다", 401),
    JWT_UNMATCHED_CLAIMS(-206, "토큰 인증 정보가 일치하지 않습니다", 401),
    AUTHENTICATION_SETTING_FAIL(-207, "인증정보 처리에 실패했습니다.", 500),
    INVALID_REFRESH_TOKEN(-208, "리프레시 토큰이 잘못되었거나 30일 이상 경과한 토큰입니다.", 400),
    INVALID_CSRF_TOKEN(-209, "CSRF 토큰이 잘못되었거나 30일 이상 경과한 토큰입니다.", 400),

    //Util
    FILE_CREATE_ERROR(-300, "파일 생성 에러입니다..", 500),
    MAIL_SEND_ERROR(-301, "이메일 발송 에러입니다.", 500),
    MAIL_SEND_CREATE_HTML_ERROR(-302, "이메일 발송 HTML 생성 중 문제가 발생했습니다.", 500),
    SMS_SEND_ERROR(-303, "SMS 문자 발송 에러입니다.", 500),
    FCM_SEND_ERROR(-304, "FCM 푸쉬 알림 발송 에러입니다.", 500),
    MAIL_SEND_FILE_ERROR(-305, "이메일 발송 중 파일 관련 에러입니다.", 500),
    FILE_CREATE_PARAMETER_ERROR(-306, "파일 생성에 필요한 서버 내부 파라미터 값 에러입니다.", 500),
    SMS_RESULT_PARSING_ERROR(-307, "SMS 문자 결과 파싱 서버 에러입니다.", 500),
    SMS_SEND_FAIL(-308, "SMS 문자 발송에 실패했습니다.", 500),
    CODE_GENERATOR_ERROR(-309, "코드 데이터 생성 에러입니다.", 500),
    REST_SEND_ERROR(-310, "다른 rest api로 요청 발송 중 에러가 발생했습니다.", 500),
    EXCEL_UPLOAD_ERROR(-311, "유효한 엑셀 파일이 아닙니다.", 400),
    INTERNATIONAL_AGE_ERROR(-312, "올바른 형식의 주민등록번호를 입력하세요 (예: YYYYMMDD-SXXXXXX)", 400),
    EXCEL_CREATE_FAIL(-313, "엑셀 파일 생성에 실패하였습니다.", 500),
    MIME_NOT_CORRECT(-314, "업로드 MimeType이 일치하지 않습니다.", 400),
    INVALID_CONTENT_TYPE(-315, "유효한 ContentType를 입력하세요", 400),
    S3_FILE_UPLOAD_ERROR(-1200, "S3 업로드가 실패되었습니다", 500),
    S3_FILE_DELETE_ERROR(-1200, "S3 삭제가 실패되었습니다", 500),

    //Event(Alarm)
    ALARM_EVENT_ERROR(-400, "알람 발송 중 에러가 발생했습니다.", 500),
    ALARM_EMAIL_TARGET_HISTORY_ERROR(-401, "이메일을 대상으로한 알람 요청은 히스토리에 저장할 수 없습니다.", 400),
    ALARM_CREATE_TARGET_ERROR(-402, "알람 타겟 생성 에러입니다. 알람 메일 타겟을 확인해주세요.", 500),
    ALARM_READING_JSON_FILE_ERROR(-403, "알람 JSON 파일을 읽는데 실패하였습니다.", 500),
    ALARM_DTO_SERIALIZER_ERROR(-404, "알람 데이터 객체 변환 문제. 알람 타입에 맞지 않는 데이터가 알람 JSON 파일에 있는지 확인해주세요.", 500),
    ALARM_JSON_PARAMETER_ERROR(-405, "알람 JSON 파라미터 변환 에러입니다.", 500),
    PHONE_AUTHENTICATION_FAILED(-406, "휴대폰 인증에 실패하였습니다.", 401),
    PHONE_AUTHENTICATION_EXPIRED(-407, "인증번호가 만료되었습니다.", 401),
    ;

    private final int errorCode;
    private final String message;
    private final int httpCode;

}
