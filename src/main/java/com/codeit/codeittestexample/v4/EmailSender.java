package com.codeit.codeittestexample.v4;

import org.springframework.stereotype.Component;

/**
 * 메일 발송 시스템을 단순화해 표현한 컴포넌트다.
 *
 * <p>테스트에서는 이 컴포넌트를 목으로 대체해 호출 여부만 검증한다.
 */
@Component
public class EmailSender {

    /**
     * 메일 발송을 시도한다.
     *
     * @param to 수신자 이메일
     * @param message 발송할 메시지
     * @return 예제 코드에서는 항상 {@code false}
     */
    public boolean sendEmail(String to, String message) {
        return false;
    }
}
