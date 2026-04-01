package com.codeit.codeittestexample.v6.repository;

import com.codeit.codeittestexample.v6.entity.PointAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * {@link PointAccount} 엔티티를 조회하는 리포지토리다.
 */
public interface V6PointAccountRepository extends JpaRepository<PointAccount, Long> {

    /**
     * 사용자 ID로 포인트 계정을 조회한다.
     *
     * @param userId 사용자 ID
     * @return 조회 결과를 감싼 {@link Optional}
     */
    Optional<PointAccount> findByUserId(String userId);
}
