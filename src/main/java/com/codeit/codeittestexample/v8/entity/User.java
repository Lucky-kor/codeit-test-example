package com.codeit.codeittestexample.v8.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * v8 웹 계층 예제에서 사용하는 사용자 모델이다.
 *
 * <p>컨트롤러, DTO, MockMvc 테스트가 HTTP 요청과 응답 본문을 주고받는
 * 가장 단순한 데이터 구조를 보여 주기 위해 사용된다.
 */
@NoArgsConstructor
@Getter
@Setter
public class User {

    /**
     * 사용자 식별자다.
     */
    private Long id;

    /**
     * 사용자 이름이다.
     */
    private String name;

    /**
     * 사용자 이메일이다.
     */
    private String email;
}
