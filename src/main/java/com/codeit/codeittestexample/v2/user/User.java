package com.codeit.codeittestexample.v2.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * 이메일 유니크 제약을 가진 사용자 엔티티다.
 *
 * <p>중복 저장 시 어떤 예외가 발생하는지 테스트하기 위한 학습용 모델이다.
 */
@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(name = "uk_users_email", columnNames = "email"))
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
     * 사용자 이메일이다.
     */
    @Column(nullable = false, length = 150)
    private String email;

    /**
     * 사용자 이름이다.
     */
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected User() {}

    /**
     * 이메일과 이름으로 사용자를 생성한다.
     *
     * @param email 사용자 이메일
     * @param name 사용자 이름
     */
    public User(String email, String name) {
        this.email = email;
        this.name = name;
    }
}
