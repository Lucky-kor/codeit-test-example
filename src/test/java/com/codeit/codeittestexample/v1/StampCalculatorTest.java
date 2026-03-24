package com.codeit.codeittestexample.v1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link StampCalculator}의 순수 계산 로직을 검증하는 테스트다.
 *
 * <p>간단한 값 검증과 여러 객체를 조합해 입력을 준비하는 방식 모두를 복습할 수 있다.
 */
class StampCalculatorTest {

    /**
     * 현재 스탬프 수와 적립 스탬프 수를 합산하는 규칙을 검증한다.
     */
    @Test
    @DisplayName("현재 스탬프 수와 적립 스탬프 수를 더해 총합을 반환해야 합니다.")
    void calculateStampCount() {
        // given
        int nowCount = 5;
        int earned = 3;

        // when
        int actual = StampCalculator.calculateStampCount(nowCount, earned);

        // then
        int expected = nowCount + earned;
        assertEquals(expected, actual);
    }

    /**
     * 주문 항목의 수량 총합이 적립 스탬프 수로 계산되는지 검증한다.
     */
    @Test
    @DisplayName("주문에 포함된 모든 커피 수량을 합산하여 반환해야 합니다.")
    void calculateEarnedStampCount() {
        // given
        Order order = new Order();
        OrderCoffee orderCoffee1 = new OrderCoffee();
        orderCoffee1.setQuantity(3);
        OrderCoffee orderCoffee2 = new OrderCoffee();
        orderCoffee2.setQuantity(5);
        order.setOrderCoffees(List.of(orderCoffee1, orderCoffee2));

        // when
        int actual = StampCalculator.calculateEarnedStampCount(order);

        // then
        int expected = 8;
        assertEquals(expected, actual);
    }
}
