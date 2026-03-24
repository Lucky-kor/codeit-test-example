package com.codeit.codeittestexample.v6.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * 포인트 계정을 저장하는 단순 JPA 엔티티 예시다.
 *
 * <p>v6 예제에서는 포인트 사용 이력과 함께 저장되는 기본 구조를 설명하기 위해 사용된다.
 */
@Entity
public class PointAccount {

    /**
     * 데이터베이스가 생성하는 계정 식별자다.
     */
    @Id
    @GeneratedValue
    private Long id;

    /**
     * 포인트를 소유한 사용자 ID다.
     */
    @Column(nullable = false, unique = true)
    private String userId;

    /**
     * 현재 잔액이다.
     */
    @Column(nullable = false)
    private long balance;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected PointAccount() {}

    /**
     * 사용자 ID와 잔액으로 포인트 계정을 생성한다.
     *
     * @param userId 사용자 ID
     * @param balance 초기 잔액
     */
    public PointAccount(String userId, long balance) {
        this.userId = userId;
        this.balance = balance;
    }

    /**
     * 현재 잔액을 반환한다.
     *
     * @return 현재 잔액
     */
    public long getBalance() {
        return balance;
    }

    /**
     * 사용자 ID를 반환한다.
     *
     * @return 사용자 ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * 포인트를 사용한다.
     *
     * @param amount 사용할 금액
     * @param perTxLimit 1회 사용 한도
     * @throws IllegalArgumentException 금액이 유효하지 않으면 발생한다
     * @throws IllegalStateException 잔액이 부족하면 발생한다
     */
    public void use(long amount, long perTxLimit) {
        if (amount <= 0 || amount > perTxLimit) {
            throw new IllegalArgumentException("invalid amount");
        }
        if (balance < amount) {
            throw new IllegalStateException("insufficient");
        }
        balance -= amount;
    }

    /**
     * 포인트를 충전한다.
     *
     * @param amount 충전 금액
     */
    public void charge(long amount) {
        balance += amount;
    }
}
