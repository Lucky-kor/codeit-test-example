package com.codeit.codeittestexample.v1;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 커피 한 종류의 기본 정보를 담는 단순 도메인 객체다.
 *
 * <p>테스트에서는 setter를 이용해 필요한 상태를 빠르게 조립하는 예시로 사용된다.
 */
@NoArgsConstructor
@Getter
@Setter
public class Coffee {

    /**
     * 사용자에게 노출할 커피 이름이다.
     */
    private String name;

    /**
     * 커피 한 잔의 가격이다.
     */
    private int price;
}
