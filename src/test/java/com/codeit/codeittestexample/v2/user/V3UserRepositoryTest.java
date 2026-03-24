package com.codeit.codeittestexample.v2.user;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link User} 엔티티의 이메일 유니크 제약 조건을 검증하는 테스트다.
 */
@DataJpaTest
class V3UserRepositoryTest {

    /**
     * 테스트 대상 사용자 리포지토리다.
     */
    @Autowired
    private UserRepository userRepository;

    /**
     * 같은 이메일을 가진 사용자를 두 번 저장하면 예외가 발생하는지 검증한다.
     */
    @Test
    @DisplayName("동일한 이메일을 가진 두 사용자를 저장하면 UNIQUE 제약으로 예외가 발생합니다.")
    void should_fail_when_duplicateEmail() {
        // given
        User user1 = new User("lucky@cat.cat", "김러키");
        User user2 = new User("lucky@cat.cat", "김라떼");

        userRepository.save(user1);

        // when, then
        assertThrows(DataIntegrityViolationException.class,
                () -> userRepository.save(user2));
    }
}
