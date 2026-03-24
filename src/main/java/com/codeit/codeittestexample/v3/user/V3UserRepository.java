package com.codeit.codeittestexample.v3.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * {@link User} 엔티티를 조회하는 리포지토리다.
 *
 * <p>메서드 이름 파생이 아닌 JPQL 기반 {@code @Query} 선언 방식을 연습하기 위해 사용된다.
 */
public interface V3UserRepository extends JpaRepository<User, Long> {

    /**
     * 이메일과 상태를 동시에 만족하는 사용자를 조회한다.
     *
     * @param email 조회할 이메일
     * @param status 조회할 상태
     * @return 조건에 맞는 사용자를 담은 {@link Optional}
     */
    @Query("SELECT u FROM V3User u WHERE u.email = :email AND u.status = :status")
    Optional<User> findByEmailAndStatus(
            @Param("email") String email,
            @Param("status") Status status);
}
