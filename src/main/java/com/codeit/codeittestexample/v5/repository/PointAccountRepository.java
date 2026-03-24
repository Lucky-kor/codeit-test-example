package com.codeit.codeittestexample.v5.repository;

import com.codeit.codeittestexample.v5.entity.PointAccount;

import java.util.Optional;

/**
 * 포인트 계정 저장소가 제공해야 할 최소 기능을 정의한 인터페이스다.
 *
 * <p>테스트에서는 이 인터페이스를 Mockito로 목 처리해 서비스 로직만 검증한다.
 */
public interface PointAccountRepository {

    /**
     * 사용자 ID로 포인트 계정을 조회한다.
     *
     * @param userId 사용자 ID
     * @return 조회 결과를 감싼 {@link Optional}
     */
    Optional<PointAccount> findByUserId(String userId);

    /**
     * 포인트 계정을 저장한다.
     *
     * @param account 저장할 계정
     */
    void save(PointAccount account);
}
