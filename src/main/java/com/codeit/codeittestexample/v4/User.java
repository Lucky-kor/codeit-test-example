package com.codeit.codeittestexample.v4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * 회원 가입 예제에서 사용하는 사용자 엔티티다.
 *
 * <p>이메일과 전화번호에 유니크 제약을 두고, 서비스 테스트에서는 이 엔티티를
 * 생성/조회 결과로 사용한다.
 */
@Entity
@Getter
@Setter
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
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * 사용자 이메일이다.
     */
    @Column(nullable = false, length = 150, unique = true)
    private String email;

    /**
     * 사용자 전화번호다.
     */
    @Column(nullable = false, unique = true, length = 11)
    private String phone;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected User() {
    }

    /**
     * 이름, 이메일, 전화번호를 지정해 사용자 객체를 생성한다.
     *
     * @param name 사용자 이름
     * @param email 사용자 이메일
     * @param phone 사용자 전화번호
     */
    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
