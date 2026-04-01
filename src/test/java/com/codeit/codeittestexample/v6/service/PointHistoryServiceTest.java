package com.codeit.codeittestexample.v6.service;

import com.codeit.codeittestexample.v6.entity.PointAccount;
import com.codeit.codeittestexample.v6.entity.PointHistory;
import com.codeit.codeittestexample.v6.repository.PointHistoryRepository;
import com.codeit.codeittestexample.v6.repository.V6PointAccountRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureTestDatabase
class PointHistoryServiceTest {

    @Autowired
    PointHistoryService pointHistoryService;
    @Autowired
    V6PointAccountRepository pointAccountRepository;

    @MockitoBean
    PointHistoryRepository pointHistoryRepository;

    @Test
    @DisplayName("잔액과 히스토리가 잘 영속화 되어야 합니다.")
    void success_commits_balance_change_and_history() {
        // given
        String userId = "user1";
        long amount = 1_000L;
        // 포인트 사용을 위해 내 계좌 정보 하나 개설
        pointAccountRepository.save(new PointAccount(userId, 100_000L));

        // when
        long after = pointHistoryService.useWithHistory(userId, amount, 100_000L);

        // then
        assertEquals(99_000L, after);
        assertEquals(99_000L, pointAccountRepository.findByUserId(userId)
                .orElseThrow().getBalance());
    }

    @Test
    @DisplayName("실패시 롤백이 진행되어야 합니다.")
    void history_failure_rolls_back_point() {
        // given
        String userId = "user2";
        long amount = 10_000L;
        // 계좌 생성
        PointAccount acc = pointAccountRepository.save(new PointAccount(userId, 30_000L));

        // 예외 발생하도록 모킹 정의
        when(pointHistoryRepository.save(any(PointHistory.class)))
                .thenThrow(new RuntimeException("history storage failed"));

        // when, then
        assertThrows(RuntimeException.class,
                () -> pointHistoryService.useWithHistory(userId, amount, 100_000L));
        // 잔액이 롤백 되었는지 검증
        long balance = pointAccountRepository.findByUserId(userId).orElseThrow().getBalance();
        assertEquals(30_000L, balance);

    }
}