package com.codeit.codeittestexample.v9.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * v9 종단 간 테스트에서 사용하는 사용자 JPA 엔티티다.
 *
 * <p>컨트롤러 요청부터 서비스, 리포지토리, 데이터베이스 저장까지
 * 한 흐름으로 검증하기 위한 최소한의 사용자 모델을 제공한다.
 */
@Entity
@Setter
@Getter
@Table(name = "users")
public class User {

    /**
     * 데이터베이스가 생성하는 사용자 식별자다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 사용자 이름이다.
     */
    @Column(nullable = false)
    private String name;

    /**
     * 중복될 수 없는 사용자 이메일이다.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected User() {}

    /**
     * 이름과 이메일로 사용자 객체를 생성한다.
     *
     * @param name 사용자 이름
     * @param email 사용자 이메일
     */
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
