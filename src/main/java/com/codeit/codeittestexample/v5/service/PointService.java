package com.codeit.codeittestexample.v5.service;

import com.codeit.codeittestexample.v5.entity.PointAccount;
import com.codeit.codeittestexample.v5.repository.PointAccountRepository;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.boot.model.naming.IllegalIdentifierException;

/**
 * 포인트 충전과 사용을 담당하는 서비스다.
 *
 * <p>이 클래스는 생성자 주입과 setter 주입을 모두 보여 주며,
 * 테스트에서는 1회 사용 한도와 저장소 상호작용을 검증한다.
 */
@NoArgsConstructor
@Setter
public class PointService {

    /**
     * 포인트 계정을 조회/저장하는 저장소다.
     */
    private PointAccountRepository repository;

    /**
     * 한 번의 사용 요청에서 허용할 최대 포인트다.
     */
    private long perTxLimit;

    /**
     * 저장소와 1회 사용 한도를 지정해 서비스를 생성한다.
     *
     * @param repository 포인트 계정 저장소
     * @param perTxLimit 1회 사용 한도
     */
    public PointService(PointAccountRepository repository, long perTxLimit) {
        this.repository = repository;
        this.perTxLimit = perTxLimit;
    }

    /**
     * 사용자의 포인트를 충전한다.
     *
     * @param userId 충전 대상 사용자 ID
     * @param amount 충전 금액
     * @return 충전 후 잔액
     */
    public long charge(String userId, long amount) {
        PointAccount account = repository.findByUserId(userId)
                .orElse(new PointAccount(userId, 0));
        account.charge(amount);
        repository.save(account);
        return account.getBalance();
    }

    /**
     * 사용자의 포인트를 차감한다.
     *
     * @param userId 차감 대상 사용자 ID
     * @param amount 사용할 포인트 금액
     * @return 사용 후 잔액
     * @throws IllegalIdentifierException 해당 사용자의 계정이 없으면 발생한다
     */
    public long use(String userId, long amount) {
        PointAccount account = repository.findByUserId(userId)
                .orElseThrow(() -> new IllegalIdentifierException("No such account"));
        account.use(amount, perTxLimit);
        repository.save(account);
        return account.getBalance();
    }
}
