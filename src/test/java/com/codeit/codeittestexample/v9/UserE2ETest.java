package com.codeit.codeittestexample.v9;

import com.codeit.codeittestexample.v9.entity.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 사용자 등록부터 조회까지 전체 애플리케이션 흐름을 검증하는 E2E 테스트다.
 *
 * <p>v9에서는 컨트롤러, 서비스, 리포지토리, DB 저장이 모두 연결된 상태에서
 * 실제 HTTP 요청과 응답을 통해 기능이 끝까지 동작하는지 확인한다.
 */
@SpringBootTest
@AutoConfigureMockMvc
class UserE2ETest {

    /**
     * 가상 HTTP 요청을 실행하는 테스트 도구다.
     */
    @Autowired
    private MockMvc mvc;

    /**
     * 요청 본문을 JSON으로 직렬화하는 객체다.
     */
    @Autowired
    private ObjectMapper om;

    /**
     * 사용자 등록 후 같은 사용자를 단건 조회할 수 있는지 검증한다.
     */
    @Test
    @DisplayName("사용자 등록 이후에, 해당 사용자는 단건 조회가 가능해야 합니다.")
    void user_create_after_find() throws Exception {
        // 사용자 등록
        // given
        User reqUser = new User("김러키", "lucky@google.com");
        String jsonBody = om.writeValueAsString(reqUser);

        // when
        ResultActions actions = mvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody));

        // then
        actions.andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(reqUser.getName()))
                .andExpect(jsonPath("$.email").value(reqUser.getEmail()));


        // 사용자 조회
        // given
        String data = actions.andReturn().getResponse().getContentAsString();
        Number userId = JsonPath.read(data, "$.id");
        Long id = userId.longValue();

        // when
        ResultActions getActions = mvc.perform(get("/users/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(reqUser.getName()))
                .andExpect(jsonPath("$.email").value(reqUser.getEmail()));
    }
}
