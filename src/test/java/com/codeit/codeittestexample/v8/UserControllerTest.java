package com.codeit.codeittestexample.v8;

import com.codeit.codeittestexample.v8.controller.V8UserController;
import com.codeit.codeittestexample.v8.entity.User;
import com.codeit.codeittestexample.v8.service.V8UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * {@link V8UserController}의 웹 계층 동작을 MockMvc로 검증하는 테스트다.
 *
 * <p>v8에서는 요청 매핑, Bean Validation, 예외 응답 포맷, 상태 코드 검증을
 * 실제 HTTP 요청 형태로 확인하는 흐름을 연습한다.
 */
@AutoConfigureMockMvc
@WebMvcTest(V8UserController.class)
class UserControllerTest {

    /**
     * 가상 HTTP 요청을 실행하는 테스트 도구다.
     */
    @Autowired
    MockMvc mockMvc;

    /**
     * 요청/응답 JSON 직렬화를 돕는 객체다.
     */
    @Autowired
    ObjectMapper om;

    /**
     * 웹 계층 테스트에서 목으로 대체한 사용자 서비스다.
     */
    @MockitoBean
    V8UserService v8UserService;

    /**
     * 사용자 단건 조회 요청이 200 응답과 올바른 본문을 반환하는지 검증한다.
     */
    @Test
    @DisplayName("사용자 단건조회 요청이 정확히 매핑되고 성공시 200을 응답해야 합니다.")
    void getUserById() throws Exception {
        // given
        User user = new User();
        user.setId(1L);
        user.setName("김러키");
        user.setEmail("lucky@google.com");

        when(v8UserService.findById(anyLong()))
                .thenReturn(user);
        // when, then
        mockMvc.perform(get("/api/users/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("김러키"));

        then(v8UserService).should().findById(anyLong());
    }

    /**
     * 사용자 생성 요청의 본문 검증이 실패하면 400 응답이 반환되는지 검증한다.
     */
    @Test
    @DisplayName("사용자 생성 시 입력값 검증 실패시 400과 메시지를 반환해야 합니다.")
    void getUserByIdBadRequest() throws Exception {
        // given
//        String json = "{\"name\":\"a\", \"email\": \"lucky\"}";
//        User user = new User();
//        user.setId(1L);
//        user.setName("lucky");
//        user.setEmail("lucky@google.com");
//
//        String omJson = om.writeValueAsString(user);
        String json = """
                {"name": "lucky", "email": "asd"}
                """;
        // when, then
        ResultActions actions = mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    /**
     * 정상 사용자 생성 요청이 201 응답과 생성 결과 본문을 반환하는지 검증한다.
     */
    @Test
    @DisplayName("사용자 생성 시 201을 반환해야 합니다.")
    void getUserByIdCreatedRequest() throws Exception {
        // given
        User user = new User();
        user.setId(1L);
        user.setName("lucky");
        user.setEmail("lucky@cat.cat");
        String json = """
                {"name": "lucky", "email": "lucky@cat.cat"}
                """;
        when(v8UserService.create(any(User.class)))
                .thenReturn(user);
        // when, then
        ResultActions actions = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("lucky"))
                .andExpect(jsonPath("$.email").value("lucky@cat.cat"));
    }

    /**
     * 음수 ID 요청 시 검증 오류 응답 본문이 반환되는지 검증한다.
     */
    @Test
    @DisplayName("유저의 식별자는 음수가 들어올 경우 에러메시지를 포함한 응답을 반환해야 합니다.")
    void failure_user_find_error_response() throws Exception {
        // given

        // when, then
        mockMvc.perform(get("/api/users/{id}", -1L))
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.errorCode").value("ERROR301"))
                .andExpect(jsonPath("$.errorMessage").exists());
    }

    /**
     * 연속된 웹 요청 시나리오를 통해 생성 후 조회 흐름 예시를 보여 준다.
     */
    @Test
    @DisplayName("사용자 단건조회 요청이 정확히 매핑되고 성공시 200을 응답해야 합니다. (통합 테스트 예시)")
    void getUserById2() throws Exception {
        // given
        User user = new User();
        user.setId(1L);
        user.setName("김러키");
        user.setEmail("lucky@google.com");

        // 유저 영속화 선결작업
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(user)));

        // when, then
        mockMvc.perform(get("/api/users/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("김러키"));
    }
}
