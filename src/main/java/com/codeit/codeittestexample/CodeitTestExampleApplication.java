package com.codeit.codeittestexample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * 애플리케이션의 부트스트랩 클래스다.
 *
 * <p>이 클래스를 통해 스프링 부트가 어떤 클래스를 시작점으로 삼아
 * 컴포넌트 스캔과 자동 설정을 시작하는지 확인할 수 있다.
 */
@SpringBootApplication
@EnableJpaAuditing
public class CodeitTestExampleApplication {

    /**
     * 애플리케이션을 실행한다.
     *
     * @param args 실행 시 전달되는 커맨드라인 인자
     */
    public static void main(String[] args) {
        SpringApplication.run(CodeitTestExampleApplication.class, args);
    }

}
