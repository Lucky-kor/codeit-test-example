package com.codeit.codeittestexample.v3.order;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * {@link OrderRepository}의 파생 쿼리 메서드를 검증하는 테스트다.
 *
 * <p>상태, 시각, 금액 조건이 모두 포함된 긴 메서드명이 원하는 조건으로 해석되는지 확인한다.
 */
@DataJpaTest
class OrderRepositoryTest {

    /**
     * 테스트 대상 주문 리포지토리다.
     */
    @Autowired
    private OrderRepository orderRepository;

    /**
     * 복합 조건 파생 쿼리가 조건을 모두 만족하는 주문만 조회하는지 검증한다.
     */
    @Test
    @DisplayName("복잡한 메서드명 기반 쿼리 메서드 테스트")
    void findByStatusAndCreatedAtBeforeAndTotalAmountGreaterThan() {
        // given
        orderRepository.save(new CustomerOrder(
                OrderStatus.COMPLETED,
                LocalDateTime.now().minusDays(5),
                10000));

        // when
        List<CustomerOrder> results = orderRepository.findByStatusAndCreatedAtBeforeAndTotalAmountGreaterThan(
                OrderStatus.COMPLETED,
                LocalDateTime.now(),
                5000
        );

        // then
        assertEquals(1, results.size());
    }
}
