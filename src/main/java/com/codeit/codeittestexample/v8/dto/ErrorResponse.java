package com.codeit.codeittestexample.v8.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 검증 실패 시 내려주는 공통 오류 응답 DTO다.
 *
 * <p>v8 예제에서는 컨트롤러 파라미터 검증 실패가 일정한 JSON 구조로
 * 반환되는지 확인하기 위해 사용된다.
 */
@AllArgsConstructor
@Getter
public class ErrorResponse {

    /**
     * 클라이언트가 오류 유형을 식별할 수 있는 코드다.
     */
    private String errorCode;

    /**
     * 화면에 표시할 수 있는 오류 메시지다.
     */
    private String errorMessage;
}
