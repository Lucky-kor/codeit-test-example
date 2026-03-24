package com.codeit.codeittestexample.v1;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * 하나의 주문을 표현하는 객체다.
 *
 * <p>실제 비즈니스 로직은 거의 없고, {@link StampCalculator} 테스트에서
 * 주문 항목 목록을 감싸는 컨테이너 역할을 한다.
 */
@NoArgsConstructor
@Getter
@Setter
public class Order {

    /**
     * 주문에 포함된 개별 커피 항목 목록이다.
     */
    List<OrderCoffee> orderCoffees;
}
