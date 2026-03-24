package com.codeit.codeittestexample.v4;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * {@link User} 엔티티를 조회하는 리포지토리다.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * 이메일과 일치하는 사용자를 조회한다.
     *
     * @param email 조회할 이메일
     * @return 조회 결과를 감싼 {@link Optional}
     */
    Optional<User> findByEmail(String email);
}
