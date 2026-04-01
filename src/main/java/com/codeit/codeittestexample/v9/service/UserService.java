package com.codeit.codeittestexample.v9.service;

import com.codeit.codeittestexample.v9.entity.User;
import com.codeit.codeittestexample.v9.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * 사용자 생성과 조회를 처리하는 v9 서비스다.
 *
 * <p>v9 예제에서는 컨트롤러와 리포지토리 사이의 실제 비즈니스 규칙이
 * 종단 간 테스트에서 그대로 검증되는 흐름을 보여 준다.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    /**
     * 사용자 영속화를 담당하는 리포지토리다.
     */
    private final UserRepository userRepository;

    /**
     * 중복 이메일 여부를 확인한 뒤 사용자를 저장한다.
     *
     * @param user 저장할 사용자 정보
     * @return 저장된 사용자
     * @throws IllegalArgumentException 같은 이메일의 사용자가 이미 존재하면 발생한다
     */
    public User create(User user) {
        Optional<User> findUser = userRepository.findByEmail(user.getEmail());
        if(findUser.isPresent()) {
            throw new IllegalArgumentException("해당 이메일은 사용할 수 없습니다");
        }

        return userRepository.save(user);
    }

    /**
     * ID로 사용자를 조회한다.
     *
     * @param id 조회할 사용자 ID
     * @return 조회된 사용자
     * @throws IllegalArgumentException 해당 ID의 사용자가 없으면 발생한다
     */
    public User find(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 유저를 찾을 수 없습니다."));
    }
}
