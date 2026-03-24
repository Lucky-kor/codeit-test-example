package com.codeit.codeittestexample.v6.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * 포인트 사용 전후 금액을 기록하는 단순 이력 엔티티다.
 */
@Entity
public class PointHistory {

    /**
     * 데이터베이스가 생성하는 이력 식별자다.
     */
    @Id
    @GeneratedValue
    private Long id;

    /**
     * 이력이 속한 사용자 ID다.
     */
    private String userId;

    /**
     * 사용 전 잔액이다.
     */
    private long beforeAmount;

    /**
     * 이번 요청에서 사용한 금액이다.
     */
    private long usedAmount;

    /**
     * 사용 후 잔액이다.
     */
    private long afterAmount;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected PointHistory() {}

    /**
     * 사용자 ID와 사용 전후 금액 정보로 이력을 생성한다.
     *
     * @param userId 사용자 ID
     * @param before 사용 전 잔액
     * @param used 사용 금액
     * @param after 사용 후 잔액
     */
    public PointHistory(String userId, long before, long used, long after) {
        this.userId = userId;
        this.beforeAmount = before;
        this.usedAmount = used;
        this.afterAmount = after;
    }
}
