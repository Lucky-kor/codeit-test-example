package com.codeit.codeittestexample.v1;

import org.junit.jupiter.api.*;

/**
 * JUnit 5의 라이프사이클 콜백이 어떤 순서로 실행되는지 보여 주는 예제다.
 *
 * <p>{@link TestInstance.Lifecycle#PER_CLASS} 설정을 사용해 테스트 인스턴스가 재사용될 때
 * 필드 상태가 테스트 사이에 어떻게 유지되는지도 함께 관찰할 수 있다.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SampleLifeCycleTest {

    /**
     * 동일한 테스트 인스턴스를 사용할 때 상태가 누적되는지 확인하기 위한 카운터다.
     */
    private int counter = 0;

    /**
     * 전체 테스트 시작 전에 한 번만 호출된다.
     */
    @BeforeAll
    void beforeAll() {
        System.out.println("beforeAll");
    }

    /**
     * 전체 테스트 종료 후 한 번만 호출된다.
     */
    @AfterAll
    void afterAll() {
        System.out.println("afterAll");
    }

    /**
     * 각 테스트 메서드 직전에 호출된다.
     */
    @BeforeEach
    void beforeEach() {
        System.out.println("beforeEach");
    }

    /**
     * 각 테스트 메서드 직후에 호출된다.
     */
    @AfterEach
    void afterEach() {
        System.out.println("afterEach");
    }

    /**
     * 첫 번째 테스트 실행 후 카운터가 증가하는지 확인한다.
     */
    @Test
    void test1() {
        counter++;
        System.out.println("test1 실행 후 counter = " + counter);
    }

    /**
     * 두 번째 테스트에서 같은 인스턴스의 카운터가 이어서 증가하는지 확인한다.
     */
    @Test
    void test2() {
        counter++;
        System.out.println("test2 실행 후 counter = " + counter);
    }
}
