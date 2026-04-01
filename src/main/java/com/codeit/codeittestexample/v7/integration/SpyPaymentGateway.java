package com.codeit.codeittestexample.v7.integration;

import java.util.ArrayList;
import java.util.List;

/**
 * 호출 내역을 기록하는 결제 게이트웨이 스파이 구현체다.
 *
 * <p>실제 결제 연동 대신 테스트에서 호출 순서, 호출 횟수,
 * 인증 실패 시나리오를 직접 관찰하기 위해 사용된다.
 */
public class SpyPaymentGateway implements PaymentGateway {

    /**
     * 게이트웨이 메서드 호출 내역을 순서대로 저장한다.
     */
    public final List<String> calls = new ArrayList<>();

    /**
     * 인증 단계 실패를 강제로 발생시킬지 여부다.
     */
    public boolean failAuth = false;

    /**
     * 결제 승인을 흉내 내고 호출 내역을 기록한다.
     *
     * @param userId 결제를 시도하는 사용자 ID
     * @param amount 승인할 금액
     * @return 테스트용 인증 ID
     * @throws RuntimeException 실패 상태가 설정되어 있으면 발생한다
     */
    @Override
    public String authorize(String userId, long amount) {
        calls.add("authorize: " + userId + ":" + amount);
        if(failAuth) {
            throw new RuntimeException("failed to authorize");
        }
        return "AUTH-" + userId + amount;
    }

    /**
     * 결제 캡처를 흉내 내고 호출 내역을 기록한다.
     *
     * @param authId 승인 단계에서 발급된 인증 ID
     */
    @Override
    public void capture(String authId) {
        calls.add("capture: " + authId);
    }

    /**
     * 현재까지 기록된 호출 수를 반환한다.
     *
     * @return 누적 호출 수
     */
    @Override
    public int getCalls() {
        return calls.size();
    }

    /**
     * 인증 실패를 강제로 만들지 여부를 설정한다.
     *
     * @param status {@code true}면 인증 시 예외를 발생시킨다
     */
    @Override
    public void setAuthStatus(boolean status) {
        this.failAuth = status;
    }
}
