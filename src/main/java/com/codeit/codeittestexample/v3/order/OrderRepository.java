package com.codeit.codeittestexample.v3.order;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * {@link CustomerOrder} 엔티티를 조회하는 리포지토리다.
 *
 * <p>긴 메서드 이름을 사용한 스프링 데이터 JPA 파생 쿼리 문법을 보여준다.
 */
public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {

    /**
     * 상태, 생성 시각, 총액 조건을 동시에 만족하는 주문을 조회한다.
     *
     * @param status 찾을 주문 상태
     * @param before 이 시각 이전에 생성된 주문만 포함할 기준 시각
     * @param amount 이 금액보다 큰 주문만 포함할 기준 금액
     * @return 모든 조건을 만족하는 주문 목록
     */
    List<CustomerOrder> findByStatusAndCreatedAtBeforeAndTotalAmountGreaterThan(
            OrderStatus status,
            LocalDateTime before,
            int amount);
}
