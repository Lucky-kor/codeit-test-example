package com.codeit.codeittestexample.v4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link UserService}를 Mockito 기반으로 단위 테스트하는 클래스다.
 *
 * <p>리포지토리와 메일 발송 컴포넌트를 목 객체로 대체해 서비스 계층의
 * 분기 처리와 협력 객체 호출 여부를 집중적으로 검증한다.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    /**
     * 사용자 저장소를 대체하는 목 객체다.
     */
    @Mock
    private UserRepository userRepository;

    /**
     * 메일 발송 컴포넌트를 대체하는 목 객체다.
     */
    @Mock
    private EmailSender emailSender;

    /**
     * 목 객체가 주입된 실제 테스트 대상 서비스다.
     */
    @InjectMocks
    private UserService userService;

    /**
     * 리포지토리에서 조회된 사용자를 서비스가 그대로 반환하는지 검증한다.
     */
    @Test
    @DisplayName("특정 이메일로 회원을 조회할 수 있어야 합니다.")
    void findUserByEmail() {
        // given
        User user = new User("김러키", "lucky@google.com", "01012341234");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));

        // when
        User findUser = userService.findUserByEmail("lucky@google.com");

        // then
        assertNotNull(findUser);
        assertEquals(user.getEmail(), findUser.getEmail());
        assertEquals(user.getName(), findUser.getName());
        assertEquals(user.getPhone(), findUser.getPhone());
    }

    /**
     * 중복 이메일이 없으면 사용자가 저장되고 저장 결과가 반환되는지 검증한다.
     */
    @Test
    @DisplayName("회원 가입을 진행할 수 있어야 합니다.")
    void should_user_create() {
        // given
        User user = new User("김러키", "lucky@google.com", "01012341234");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(user);

        // when
        User createdUser = userService.createUser(user);

        // then
        assertNotNull(createdUser);
        assertEquals(user.getEmail(), createdUser.getEmail());
        assertEquals(user.getName(), createdUser.getName());
        assertEquals(user.getPhone(), createdUser.getPhone());
    }

    /**
     * 회원 가입 성공 시 축하 메일 발송이 정확히 한 번 호출되는지 검증한다.
     */
    @Test
    @DisplayName("회원 가입에 성공하면 이메일을 호출하는 sendEmail이 1회 호출됩니다.")
    void should_send_email_user_create_once() {
        // given
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(emailSender.sendEmail(anyString(), anyString())).thenReturn(Boolean.TRUE);
        when(userRepository.save(any(User.class))).thenReturn(new User("asd", "asd", "01012331233"));

        // when
        userService.createUser(new User("asd", "asd", "01012331233"));

        // then
        verify(emailSender, times(1)).sendEmail(anyString(), anyString());
    }

    /**
     * 중복 이메일로 가입이 실패하면 메일 발송이 일어나지 않는지 검증한다.
     */
    @Test
    @DisplayName("가입에 실패하면 메일이 발송되지 않아야 합니다.")
    void should_not_send_email_user_create_once() {
        // given
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(new User()));

        // when, then
        assertThrows(IllegalArgumentException.class,
                () -> userService.createUser(new User("asd", "asd", "01012331233")));

        verify(emailSender, never()).sendEmail(anyString(), anyString());
    }
}
