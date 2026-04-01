package com.codeit.codeittestexample.v8.controller;

import com.codeit.codeittestexample.v8.dto.UserRequestDto;
import com.codeit.codeittestexample.v8.service.V8UserService;
import com.codeit.codeittestexample.v8.dto.UserResponseDto;
import com.codeit.codeittestexample.v8.entity.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 사용자 조회와 생성 요청을 처리하는 v8 웹 컨트롤러다.
 *
 * <p>v8에서는 {@code @WebMvcTest}, 요청 검증, 예외 응답 포맷을
 * MockMvc로 검증하는 웹 계층 예제로 활용된다.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class V8UserController {

    /**
     * 웹 요청을 처리할 때 사용할 사용자 서비스다.
     */
    private final V8UserService v8UserService;

    /**
     * ID로 사용자를 조회해 응답 DTO로 반환한다.
     *
     * @param id 조회할 사용자 ID
     * @return 사용자 정보를 담은 200 응답
     */
    @GetMapping("/{id}")
    public ResponseEntity getUserById(@Positive @PathVariable("id") Long id) {
        User user = v8UserService.findById(id);
        return ResponseEntity.ok(new UserResponseDto(user));
    }

    /**
     * 사용자 생성 요청을 받아 저장 후 응답 DTO로 반환한다.
     *
     * @param dto 생성 요청 데이터
     * @return 저장된 사용자 정보를 담은 201 응답
     */
    @PostMapping
    public ResponseEntity createUser(@Valid @RequestBody UserRequestDto dto) {
        User savedUser = v8UserService.create(dto.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new UserResponseDto(savedUser));
    }
}
