package com.codeit.codeittestexample.v1;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 주문과 커피를 연결하는 항목 객체다.
 *
 * <p>어떤 주문에 어떤 커피가 몇 잔 포함되었는지를 표현한다.
 */
@NoArgsConstructor
@Getter
@Setter
public class OrderCoffee {

    /**
     * 이 항목이 가리키는 커피 정보다.
     */
    Coffee coffee;

    /**
     * 이 항목이 속한 주문이다.
     */
    Order order;

    /**
     * 동일한 커피를 몇 잔 주문했는지 나타내는 수량이다.
     */
    int quantity;
}
