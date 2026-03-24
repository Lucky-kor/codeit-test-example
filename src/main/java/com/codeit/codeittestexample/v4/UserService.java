package com.codeit.codeittestexample.v4;

import lombok.RequiredArgsConstructor;
import org.hibernate.boot.model.naming.IllegalIdentifierException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 사용자 생성, 조회, 수정, 삭제를 담당하는 서비스다.
 *
 * <p>이 클래스는 서비스 계층 단위 테스트에서 Mockito를 사용해
 * 리포지토리와 외부 메일 발송 의존성을 어떻게 대체하는지 설명하는 예제로 활용된다.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    /**
     * 사용자 영속화를 담당하는 저장소다.
     */
    private final UserRepository userRepository;

    /**
     * 회원 가입 후 축하 메일 발송을 담당하는 컴포넌트다.
     */
    private final EmailSender emailSender;

    /**
     * 새 사용자를 생성하고 축하 메일을 발송한다.
     *
     * @param user 생성할 사용자 정보
     * @return 저장된 사용자
     * @throws IllegalArgumentException 이미 같은 이메일의 사용자가 존재하면 발생한다
     */
    public User createUser(User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("User with email " + user.getEmail() + " already exists");
        }

        User createdUser = userRepository.save(user);
        emailSender.sendEmail(createdUser.getEmail(), "회원 가입을 축하합니다.");
        return createdUser;
    }

    /**
     * ID로 사용자를 조회한다.
     *
     * @param id 조회할 사용자 ID
     * @return 조회된 사용자
     * @throws IllegalArgumentException 해당 ID의 사용자가 없으면 발생한다
     */
    public User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("user not found"));
    }

    /**
     * 저장된 모든 사용자를 조회한다.
     *
     * @return 전체 사용자 목록
     */
    public List<User> findUsers() {
        return userRepository.findAll();
    }

    /**
     * 기존 사용자의 이름과 이메일을 수정한다.
     *
     * @param id 수정할 사용자 ID
     * @param user 변경할 이름과 이메일을 담은 객체
     * @return 수정 후 저장된 사용자
     * @throws IllegalArgumentException 수정 대상 사용자가 없으면 발생한다
     */
    public User updateUser(Long id, User user) {
        User findUser = findUser(id);
        findUser.setName(user.getName());
        findUser.setEmail(user.getEmail());
        return userRepository.save(findUser);
    }

    /**
     * ID를 기준으로 사용자를 삭제한다.
     *
     * @param id 삭제할 사용자 ID
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    /**
     * 이메일로 사용자를 조회한다.
     *
     * @param email 조회할 이메일
     * @return 조회된 사용자
     * @throws IllegalIdentifierException 해당 이메일의 사용자가 없으면 발생한다
     */
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalIdentifierException("user not found"));
    }
}
