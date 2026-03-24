package com.codeit.codeittestexample.v5.entity;

import lombok.Getter;

import java.util.Objects;

/**
 * 사용자별 포인트 잔액을 관리하는 도메인 객체다.
 *
 * <p>v5 테스트에서는 값 검증, 잔액 변경, 동일성 비교가 어떤 식으로 동작하는지 확인한다.
 */
@Getter
public class PointAccount {

    /**
     * 포인트 계정을 식별하는 사용자 ID다.
     */
    private final String userId;

    /**
     * 현재 포인트 잔액이다.
     */
    private long balance;

    /**
     * 사용자 ID와 초기 잔액으로 계정을 생성한다.
     *
     * @param userId 사용자 ID
     * @param initialBalance 초기 잔액
     * @throws IllegalArgumentException 사용자 ID가 비어 있거나 초기 잔액이 음수면 발생한다
     */
    public PointAccount(String userId, long initialBalance) {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("userId cannot be null or empty");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("initialBalance cannot be negative");
        }
        this.userId = userId;
        this.balance = initialBalance;
    }

    /**
     * 포인트를 충전한다.
     *
     * @param amount 충전할 금액
     * @throws IllegalArgumentException 충전 금액이 0 이하이면 발생한다
     */
    public void charge(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }
        this.balance += amount;
    }

    /**
     * 포인트를 사용한다.
     *
     * @param amount 사용할 금액
     * @param perTxLimit 1회 사용 한도
     * @throws IllegalArgumentException 사용 금액이 0 이하이거나 한도 또는 잔액을 초과하면 발생한다
     */
    public void use(long amount, long perTxLimit) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }
        if (amount > perTxLimit) {
            throw new IllegalArgumentException("amount exceeds per transaction limit");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("amount exceeds balance");
        }
        this.balance -= amount;
    }

    /**
     * 같은 사용자 ID를 가진 계정인지 비교한다.
     *
     * @param o 비교 대상 객체
     * @return 사용자 ID가 같으면 {@code true}
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PointAccount)) {
            return false;
        }
        return Objects.equals(userId, ((PointAccount) o).userId);
    }

    /**
     * 사용자 ID를 기준으로 해시 코드를 계산한다.
     *
     * @return 사용자 ID 기반 해시 코드
     */
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}
