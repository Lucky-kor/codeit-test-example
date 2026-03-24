package com.codeit.codeittestexample.v3.order;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 고객 주문 정보를 저장하는 JPA 엔티티다.
 *
 * <p>파생 쿼리 테스트에서 상태, 생성 시각, 금액 조건을 조합하는 예제로 사용된다.
 */
@Entity
@Table(name = "v3_customer_orders")
@Getter
@Setter
public class CustomerOrder {

    /**
     * 데이터베이스가 생성하는 주문 식별자다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 주문 처리 상태다.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status;

    /**
     * 주문 생성 시각이다.
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * 주문 총액이다.
     */
    @Column(name = "total_amount", nullable = false)
    private int totalAmount;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected CustomerOrder() {
    }

    /**
     * 상태, 생성 시각, 총액을 지정해 주문 객체를 생성한다.
     *
     * @param orderStatus 주문 상태
     * @param createdAt 주문 생성 시각
     * @param totalAmount 주문 총액
     */
    public CustomerOrder(OrderStatus orderStatus, LocalDateTime createdAt, int totalAmount) {
        this.status = orderStatus;
        this.createdAt = createdAt;
        this.totalAmount = totalAmount;
    }
}
