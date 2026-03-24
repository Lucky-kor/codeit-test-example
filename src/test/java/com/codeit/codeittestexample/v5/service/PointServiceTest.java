package com.codeit.codeittestexample.v5.service;

import com.codeit.codeittestexample.v5.entity.PointAccount;
import com.codeit.codeittestexample.v5.repository.PointAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * {@link PointService}의 충전/사용 로직을 Mockito 기반으로 검증하는 테스트다.
 *
 * <p>서비스 계층의 분기 검증, 예외 검증, 도메인 객체 위임 구조를 함께 복습할 수 있다.
 */
@ExtendWith(MockitoExtension.class)
class PointServiceTest {

    /**
     * 포인트 계정 저장소를 대체하는 목 객체다.
     */
    @Mock
    private PointAccountRepository pointAccountRepository;

    /**
     * 목 저장소가 주입된 실제 테스트 대상 서비스다.
     */
    @InjectMocks
    private PointService pointService;

    /**
     * 각 테스트 전에 공통 1회 사용 한도를 설정한다.
     */
    @BeforeEach
    void setUp() {
        pointService.setPerTxLimit(100_000L);
    }

    /**
     * 정상 충전 시 잔액이 충전 금액만큼 증가하는지 검증한다.
     */
    @Test
    @DisplayName("포인트를 충전할 수 있어야 합니다.")
    void charge_then_balance_increase() {
        // given
        String userId = "lucky0012";
        long amount = 10000L;
        when(pointAccountRepository.findByUserId(anyString())).thenReturn(Optional.of(new PointAccount(userId, 0)));

        // when
        long balance = pointService.charge(userId, amount);

        // then
        assertEquals(amount, balance);
    }

    /**
     * 음수 충전 요청은 예외로 처리되는지 검증한다.
     */
    @Test
    @DisplayName("마이너스 포인트를 충전하면 예외가 발생합니다.")
    void charge_then_balance_exception() {
        // given
        String userId = "lucky0012";
        long amount = -10000L;
        when(pointAccountRepository.findByUserId(anyString())).thenReturn(Optional.of(new PointAccount(userId, 0)));

        // when, then
        assertThrows(IllegalArgumentException.class,
                () -> pointService.charge(userId, amount));
    }

    /**
     * 충분한 잔액이 있으면 포인트 사용 후 잔액이 올바르게 차감되는지 검증한다.
     */
    @Test
    @DisplayName("남은 포인트보다 적은 포인트를 사용할 수 있습니다.")
    void use_success_pointAccount() {
        // given
        String userId = "lucky0012";
        long amount = 10000L;
        when(pointAccountRepository.findByUserId(anyString())).thenReturn(Optional.of(new PointAccount(userId, 100_000L)));

        // when
        long balance = pointService.use(userId, amount);

        // then
        assertEquals(100_000L - amount, balance);
    }

    /**
     * 1회 사용 한도를 초과하면 예외가 발생하는지 검증한다.
     */
    @Test
    @DisplayName("한번에 제한된 금액 이상의 포인트를 사용하면 예외가 발생합니다.")
    void use_fails_pointAccount() {
        // given
        String userId = "lucky0012";
        long amount = 200_000L;
        when(pointAccountRepository.findByUserId(anyString())).thenReturn(Optional.of(new PointAccount(userId, 300_000L)));

        // when, then
        assertThrows(IllegalArgumentException.class,
                () -> pointService.use(userId, amount));
    }

    /**
     * 보유 잔액보다 큰 금액을 사용하려 하면 예외가 발생하는지 검증한다.
     */
    @Test
    @DisplayName("가지고 있는 포인트보다 더 큰 포인트를 사용하면 예외가 발생합니다.")
    void use_fails_pointAccount2() {
        // given
        String userId = "lucky0012";
        long amount = 20_000L;
        when(pointAccountRepository.findByUserId(anyString())).thenReturn(Optional.of(new PointAccount(userId, 10_000L)));

        // when, then
        assertThrows(IllegalArgumentException.class,
                () -> pointService.use(userId, amount));
    }
}
