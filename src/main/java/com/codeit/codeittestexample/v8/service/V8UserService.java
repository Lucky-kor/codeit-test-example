package com.codeit.codeittestexample.v8.service;

import com.codeit.codeittestexample.v8.entity.User;
import org.springframework.stereotype.Service;

/**
 * v8 컨트롤러가 호출하는 사용자 서비스 예시다.
 *
 * <p>실제 구현보다 웹 계층 테스트에서 서비스 빈을 목으로 대체하는 구조를
 * 보여 주는 데 초점을 둔 단순 서비스다.
 */
@Service
public class V8UserService {

    /**
     * ID로 사용자를 조회한다.
     *
     * @param id 조회할 사용자 ID
     * @return 조회된 사용자
     */
    public User findById(long id) {
        return null;
    }

    /**
     * 사용자를 생성한다.
     *
     * @param user 저장할 사용자 정보
     * @return 저장된 사용자
     */
    public User create(User user) {
        return null;
    }
}
