package com.codeit.codeittestexample.v8.advice;

import com.codeit.codeittestexample.v8.dto.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * v8 웹 계층 예제의 검증 예외를 공통 응답으로 변환하는 어드바이스다.
 *
 * <p>컨트롤러 테스트에서 파라미터 검증 실패 시 어떤 JSON 구조가
 * 반환되는지 확인하기 위한 보조 컴포넌트다.
 */
@RestControllerAdvice
public class GlobalExceptionAdvice {

    /**
     * 경로 변수 검증 실패 예외를 표준 에러 응답으로 변환한다.
     *
     * @param e 검증 예외
     * @return 오류 코드와 메시지를 담은 400 응답
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity validation(ConstraintViolationException e) {
        String message = "정확한 식별자가 필요합니다.";
        return ResponseEntity.badRequest()
                .body(new ErrorResponse("ERROR301", message));
    }
}
