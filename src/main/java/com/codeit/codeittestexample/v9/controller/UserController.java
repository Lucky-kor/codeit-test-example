package com.codeit.codeittestexample.v9.controller;

import com.codeit.codeittestexample.v9.entity.User;
import com.codeit.codeittestexample.v9.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * v9 종단 간 테스트에서 호출하는 사용자 REST 컨트롤러다.
 *
 * <p>사용자 등록과 단건 조회 엔드포인트를 제공해 HTTP 요청부터
 * 데이터베이스 조회까지 전체 흐름을 연결한다.
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    /**
     * 사용자 비즈니스 로직을 처리하는 서비스다.
     */
    private final UserService userService;

    /**
     * 사용자를 등록한다.
     *
     * @param req 요청 본문으로 전달된 사용자 정보
     * @return 저장된 사용자와 201 상태 코드
     */
    @PostMapping
    public ResponseEntity create(@RequestBody User req) {
        User savedUser = userService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    /**
     * ID로 사용자를 조회한다.
     *
     * @param id 조회할 사용자 ID
     * @return 조회된 사용자와 200 상태 코드
     */
    @GetMapping("/{id}")
    public ResponseEntity get(@PathVariable("id") Long id) {
        User findUser = userService.find(id);
        return ResponseEntity.ok().body(findUser);
    }
}
