package com.codeit.codeittestexample.v7.service;

import com.codeit.codeittestexample.v7.integration.PaymentGateway;
import com.codeit.codeittestexample.v7.integration.SpyPaymentGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link CheckoutService}의 결제 흐름을 스파이 객체로 검증하는 테스트다.
 *
 * <p>v7에서는 외부 시스템을 흉내 내는 테스트 더블을 직접 만들어
 * 호출 순서, 호출 횟수, 실패 시 예외 처리까지 확인한다.
 */
class CheckoutServiceTest {

    /**
     * 정상 결제 시 인증과 캡처가 각각 한 번씩 호출되는지 검증한다.
     */
    @Test
    @DisplayName("인증과 캡쳐는 한번씩 진행되어야 합니다.")
    void sequence_authorize_then_capture_once_each() {
        // given
        PaymentGateway spyGateway = new SpyPaymentGateway();
        CheckoutService checkoutService = new CheckoutService(spyGateway);
        String userId = "user123";
        long amount = 1_000L;

        // when
        String authId = checkoutService.pay(userId, amount);

        // then
        assertEquals("AUTH-" + userId + amount, authId);
        assertEquals(2, spyGateway.getCalls());
    }

    /**
     * 0 이하 금액은 결제 전에 즉시 예외로 차단되는지 검증한다.
     */
    @Test
    @DisplayName("0원 이하의 가격은 결제시 예외가 발생해야 합니다.")
    void pay_failure_checkout_service() {
        // given
        PaymentGateway spyGateway = new SpyPaymentGateway();
        CheckoutService checkoutService = new CheckoutService(spyGateway);
        String userId = "user123";
        long amount = 0L;

        // when, then
        assertThrows(IllegalArgumentException.class,
                () -> checkoutService.pay(userId, amount));
    }

    /**
     * 인증 단계에서 실패가 발생하면 서비스가 예외를 변환해 던지는지 검증한다.
     */
    @Test
    @DisplayName("인증에 실패할 경우 예외가 발생해야 합니다.")
    void auth_failure_checkout_service() {
        // given
        PaymentGateway spyGateway = new SpyPaymentGateway();
        spyGateway.setAuthStatus(true);
        CheckoutService checkoutService = new CheckoutService(spyGateway);
        String userId = "user123";
        long amount = 1_000L;
        // when, then
        assertThrows(NoSuchElementException.class,
                () -> checkoutService.pay(userId, amount));
    }
}
