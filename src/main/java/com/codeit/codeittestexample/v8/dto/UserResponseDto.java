package com.codeit.codeittestexample.v8.dto;

import com.codeit.codeittestexample.v8.entity.User;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자 응답 본문을 표현하는 DTO다.
 *
 * <p>v8 컨트롤러는 엔티티를 직접 노출하지 않고 응답 전용 DTO로 변환해
 * HTTP 응답 구조를 명확하게 보여 준다.
 */
@NoArgsConstructor
@Getter
public class UserResponseDto {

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

    /**
     * 사용자 객체를 응답 DTO로 변환한다.
     *
     * @param user 응답으로 내려줄 사용자 정보
     */
    public UserResponseDto(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
    }
}
