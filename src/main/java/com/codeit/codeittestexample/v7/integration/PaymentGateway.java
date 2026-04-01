package com.codeit.codeittestexample.v7.integration;

/**
 * 결제 승인과 캡처를 추상화한 게이트웨이 인터페이스다.
 *
 * <p>v7 테스트에서는 실제 외부 연동 대신 스파이 구현체를 주입해
 * 결제 흐름의 호출 횟수와 실패 상황을 제어한다.
 */
public interface PaymentGateway {

    /**
     * 결제 승인을 요청한다.
     *
     * @param userId 결제를 시도하는 사용자 ID
     * @param amount 승인할 금액
     * @return 승인 성공 시 발급된 인증 ID
     */
    String authorize(String userId, long amount);

    /**
     * 승인된 결제를 실제로 확정한다.
     *
     * @param authId 승인 단계에서 발급된 인증 ID
     */
    void capture(String authId);

    /**
     * 현재까지 기록된 호출 수를 반환한다.
     *
     * @return 누적 호출 수
     */
    int getCalls();

    /**
     * 인증 단계의 강제 실패 여부를 설정한다.
     *
     * @param status {@code true}면 인증 단계에서 예외를 발생시킨다
     */
    void setAuthStatus(boolean status);
}
