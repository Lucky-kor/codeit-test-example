package com.codeit.codeittestexample.v2.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Check;

/**
 * 상품 정보를 저장하는 JPA 엔티티다.
 *
 * <p>이 예제는 {@code @Column} 제약 조건과 {@code @Check} 제약 조건이
 * 테스트에서 어떻게 검증되는지 보여주기 위해 만들어졌다.
 */
@Entity
@Table(name = "products")
@Check(constraints = "price >= 0")
@Getter
@Setter
public class Product {

    /**
     * 데이터베이스가 생성하는 상품 식별자다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 상품명이다.
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * 상품 가격이다.
     */
    @Column(nullable = false)
    private int price;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected Product() {
    }

    /**
     * 이름과 가격을 지정해 상품을 생성한다.
     *
     * @param name 상품명
     * @param price 상품 가격
     */
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}
