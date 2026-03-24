package com.codeit.codeittestexample.v1;

/**
 * 주문 정보로 스탬프 적립 결과를 계산하는 유틸리티 클래스다.
 *
 * <p>v1 테스트에서는 단순 덧셈 검증과 스트림 기반 합산 검증을 함께 연습한다.
 */
public class StampCalculator {

    /**
     * 현재 보유 스탬프 수와 새로 적립한 수를 합산한다.
     *
     * @param nowCount 현재 보유한 스탬프 수
     * @param earned 이번 주문으로 새로 적립한 스탬프 수
     * @return 적립 후 최종 스탬프 수
     */
    public static int calculateStampCount(int nowCount, int earned) {
        return nowCount + earned;
    }

    /**
     * 주문에 포함된 모든 커피 수량을 합산해 적립 스탬프 수를 계산한다.
     *
     * @param order 적립 대상 주문
     * @return 주문 항목 수량의 총합
     */
    public static int calculateEarnedStampCount(Order order) {
        return order.getOrderCoffees().stream()
                .map(OrderCoffee::getQuantity)
                .mapToInt(Integer::intValue)
                .sum();
    }
}
