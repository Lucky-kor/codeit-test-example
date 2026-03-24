package com.codeit.codeittestexample.v3.user;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * {@link V3UserRepository}의 JPQL 기반 조회 메서드를 검증하는 테스트다.
 */
@DataJpaTest
class V3UserRepositoryTest {

    /**
     * 테스트 대상 리포지토리다.
     */
    @Autowired
    private V3UserRepository v3UserRepository;

    /**
     * 이메일과 상태를 함께 조건으로 사용하는 JPQL 조회가 정상 동작하는지 검증한다.
     */
    @Test
    @DisplayName("@Query로 정의된 이메일+상태 검색 쿼리문이 정상적으로 유저를 반환해야 합니다.")
    void findByEmailAndStatus() {
        // given
        v3UserRepository.save(new User("test@google.com", Status.ACTIVE));

        // when
        Optional<User> result = v3UserRepository.findByEmailAndStatus("test@google.com", Status.ACTIVE);

        // then
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("test@google.com");
    }
}
