package com.codeit.codeittestexample.v8.dto;

import com.codeit.codeittestexample.v8.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 사용자 생성 요청 본문을 표현하는 DTO다.
 *
 * <p>v8 테스트에서는 Bean Validation을 이용해 입력값 검증이
 * HTTP 400 응답으로 연결되는 흐름을 설명한다.
 */
@NoArgsConstructor
@Getter
public class UserRequestDto {

    /**
     * 2자 이상 50자 이하로 입력해야 하는 사용자 이름이다.
     */
    @NotBlank(message = "이름은 필수 항목입니다.")
    @Size(min = 2, max = 50)
    private String name;

    /**
     * 이메일 형식을 만족해야 하는 사용자 이메일이다.
     */
    @Email(message = "유효한 이메일 형식이여야 합니다.")
    private String email;

    /**
     * 요청 DTO를 사용자 객체로 변환한다.
     *
     * @return 서비스 계층으로 전달할 사용자 객체
     */
    public User toEntity() {
        User user = new User();
        user.setId(1L);
        user.setName(this.name);
        user.setEmail(this.email);
        return user;
    }
}
