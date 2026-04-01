package com.codeit.codeittestexample.tdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link PasswordValidator}를 TDD 순서로 확장해 가는 과정을 보여 주는 테스트다.
 *
 * <p>가장 작은 성공 케이스부터 시작해 실패 케이스를 추가하고,
 * 이후 더 많은 규칙을 테스트로 먼저 적어 나가는 흐름을 설명한다.
 */
public class TddTest {

    /**
     * 첫 번째 단계에서 검증 메서드가 예외 없이 호출되는지 확인한다.
     */
    @Test
    @DisplayName("패스워드 유효성 검증 메서드는 실행이 가능해야 합니다.")
    void validatePassword() {
        // given
        String password = "abcd1234!";
        // when
        PasswordValidator validator = new PasswordValidator();
        Executable executorService = () -> validator.validate(password);
        // then
        assertDoesNotThrow(executorService);
    }

    /**
     * 특수문자가 없는 비밀번호는 실패하도록 요구 사항을 추가해 검증한다.
     */
    @Test
    @DisplayName("특수문자가 포함되지 않으면 실패해야 합니다.")
    public void validatePasswordWithoutSpecialCharacters() {
        // given
        String password = "abcd1234";
        PasswordValidator validator = new PasswordValidator();
        // when, then
        assertThrows(Exception.class,
                () -> validator.validate2(password));
    }

    // 다음 TDD 단계에서 순차적으로 추가할 요구 사항들이다.
    // 소문자가 꼭 포함되어야 합니다.

    // 대문자가 꼭 포함되어야 합니다.

    // 숫자가 꼭 포함되어야 합니다.

    // 8~20자 이내의 문자열이여야 합니다.
}
