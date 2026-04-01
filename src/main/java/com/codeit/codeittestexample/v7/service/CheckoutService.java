package com.codeit.codeittestexample.v7.service;

import com.codeit.codeittestexample.v7.integration.PaymentGateway;

import java.util.NoSuchElementException;

/**
 * 결제 인증과 캡처 순서를 조정하는 서비스다.
 *
 * <p>v7 예제에서는 외부 결제 게이트웨이를 스파이 객체로 대체해
 * 호출 순서, 호출 횟수, 예외 전환을 어떻게 검증하는지 설명한다.
 */
public class CheckoutService {

    /**
     * 외부 결제 시스템과 통신하는 게이트웨이다.
     */
    private final PaymentGateway pg;

    /**
     * 결제 게이트웨이를 주입받아 서비스를 생성한다.
     *
     * @param pg 결제 승인/캡처를 담당하는 게이트웨이
     */
    public CheckoutService(PaymentGateway pg) {
        this.pg = pg;
    }

    /**
     * 결제 인증 후 캡처를 수행하고 인증 ID를 반환한다.
     *
     * @param userId 결제 요청 사용자 ID
     * @param amount 결제 금액
     * @return 결제 승인 후 발급된 인증 ID
     * @throws IllegalArgumentException 결제 금액이 0 이하이면 발생한다
     * @throws NoSuchElementException 결제 인증 단계가 실패하면 발생한다
     */
    public String pay(String userId, long amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        String authId;
        try {
            authId = pg.authorize(userId, amount);
        } catch (RuntimeException re) {
            throw new NoSuchElementException("payment auth failed");
        }
        pg.capture(authId);
        return authId;
    }
}
