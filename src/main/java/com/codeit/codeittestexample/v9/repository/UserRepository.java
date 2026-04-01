package com.codeit.codeittestexample.v9.repository;

import com.codeit.codeittestexample.v9.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * {@link User} 엔티티를 저장하고 조회하는 JPA 리포지토리다.
 *
 * <p>v9에서는 HTTP 요청 이후 실제 DB 상태를 확인하는 E2E 흐름에서
 * 이메일 중복 검사와 ID 조회를 담당한다.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * 이메일로 사용자를 조회한다.
     *
     * @param email 조회할 이메일
     * @return 해당 이메일의 사용자
     */
    Optional<User> findByEmail(String email);
}
