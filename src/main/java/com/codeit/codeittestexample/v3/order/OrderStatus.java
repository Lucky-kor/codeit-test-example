package com.codeit.codeittestexample.v3.order;

/**
 * 주문의 처리 상태를 나타낸다.
 */
public enum OrderStatus {

    /**
     * 아직 처리가 시작되지 않은 주문이다.
     */
    PENDING,

    /**
     * 정상적으로 완료된 주문이다.
     */
    COMPLETED,

    /**
     * 취소된 주문이다.
     */
    CANCELLED
}
