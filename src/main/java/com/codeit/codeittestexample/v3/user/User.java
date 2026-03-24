package com.codeit.codeittestexample.v3.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * 이메일과 상태를 저장하는 v3 사용자 엔티티다.
 *
 * <p>이 클래스는 {@link V3UserRepository}의 {@code @Query} 예제에서
 * 엔티티 이름 {@code V3User}가 JPQL에 어떻게 사용되는지 보여준다.
 */
@Entity(name = "V3User")
@Table(name = "v3_users")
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
     * 사용자 상태다.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;

    /**
     * JPA가 엔티티를 생성할 때 사용하는 기본 생성자다.
     */
    protected User() {}

    /**
     * 이메일과 상태를 지정해 사용자 객체를 생성한다.
     *
     * @param email 사용자 이메일
     * @param status 사용자 상태
     */
    public User(String email, Status status) {
        this.email = email;
        this.status = status;
    }
}
