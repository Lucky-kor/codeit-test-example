package com.codeit.codeittestexample.v6.service;

import com.codeit.codeittestexample.v6.entity.PointAccount;
import com.codeit.codeittestexample.v6.entity.PointHistory;
import com.codeit.codeittestexample.v6.repository.PointHistoryRepository;
import com.codeit.codeittestexample.v6.repository.V6PointAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PointHistoryService {
    private final V6PointAccountRepository pointAccountRepository;
    private final PointHistoryRepository pointHistoryRepository;

    @Transactional
    public long useWithHistory(String userId, long amount, long perTxLimit) {
        // 내 포인트 계정 조회
        PointAccount acc = pointAccountRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("account not found"));
        // 잔액 조회
        long before = acc.getBalance();
        // 사용 포인트 차감
        acc.use(amount, perTxLimit);
        pointAccountRepository.save(acc);
        // 사용 기록 저장
        pointHistoryRepository.save(new PointHistory(userId, before, amount, acc.getBalance()));

        return acc.getBalance();
    }
}
