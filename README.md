# Codeit Test Example Study Guide

## 이 프로젝트를 보는 추천 순서

1. `v1`에서 가장 기본적인 단위 테스트와 JUnit 라이프사이클을 익힙니다.
2. `v2`에서 JPA 엔티티 제약 조건과 `@DataJpaTest`를 확인합니다.
3. `v3`에서 파생 쿼리 메서드와 `@Query` 기반 JPQL을 비교합니다.
4. `v4`에서 Mockito를 이용한 서비스 계층 단위 테스트를 학습합니다.
5. `v5`에서 도메인 규칙 검증과 서비스 테스트를 함께 봅니다.
6. `v6`에서 트랜잭션과 롤백이 포함된 포인트 이력 저장 구조를 확인합니다.
7. `v7`에서 스파이 객체로 외부 연동 호출 횟수와 실패 흐름을 검증합니다.
8. `v8`에서 `@WebMvcTest`와 MockMvc로 웹 계층 테스트를 학습합니다.
9. `v9`에서 `@SpringBootTest` 기반 E2E 테스트를 읽어 봅니다.
10. `tdd`에서 테스트를 먼저 작성하며 요구 사항을 확장하는 흐름을 따라갑니다.

## 전체 구조 한눈에 보기

| 버전 | 핵심 학습 주제 | 먼저 볼 파일 | 함께 볼 테스트 |
| --- | --- | --- | --- |
| `v1` | 순수 자바 객체, 정적 메서드 테스트, JUnit 라이프사이클 | `src/main/java/com/codeit/codeittestexample/v1/StampCalculator.java` | `src/test/java/com/codeit/codeittestexample/v1/StampCalculatorTest.java`, `src/test/java/com/codeit/codeittestexample/v1/SampleLifeCycleTest.java` |
| `v2` | JPA 엔티티 제약 조건, `@DataJpaTest`, 리포지토리 저장/조회 | `src/main/java/com/codeit/codeittestexample/v2/product/Product.java` | `src/test/java/com/codeit/codeittestexample/v2/product/ProductRepositoryTest.java`, `src/test/java/com/codeit/codeittestexample/v2/user/V3UserRepositoryTest.java` |
| `v3` | 파생 쿼리 메서드, enum 조건 조회, `@Query`와 JPQL | `src/main/java/com/codeit/codeittestexample/v3/order/OrderRepository.java`, `src/main/java/com/codeit/codeittestexample/v3/user/V3UserRepository.java` | `src/test/java/com/codeit/codeittestexample/v3/order/OrderRepositoryTest.java`, `src/test/java/com/codeit/codeittestexample/v3/user/V3UserRepositoryTest.java` |
| `v4` | Mockito 기반 서비스 단위 테스트, 목 객체, 호출 검증 | `src/main/java/com/codeit/codeittestexample/v4/UserService.java` | `src/test/java/com/codeit/codeittestexample/v4/UserServiceTest.java` |
| `v5` | 도메인 규칙 검증, 서비스와 도메인 역할 분리, 예외 시나리오 테스트 | `src/main/java/com/codeit/codeittestexample/v5/entity/PointAccount.java`, `src/main/java/com/codeit/codeittestexample/v5/service/PointService.java` | `src/test/java/com/codeit/codeittestexample/v5/service/PointServiceTest.java` |
| `v6` | 트랜잭션, 롤백, 포인트 이력 영속화 | `src/main/java/com/codeit/codeittestexample/v6/service/PointHistoryService.java`, `src/main/java/com/codeit/codeittestexample/v6/entity/PointHistory.java` | `src/test/java/com/codeit/codeittestexample/v6/service/PointHistoryServiceTest.java` |
| `v7` | Spy 테스트 더블, 외부 연동 호출 검증, 예외 전환 | `src/main/java/com/codeit/codeittestexample/v7/service/CheckoutService.java`, `src/main/java/com/codeit/codeittestexample/v7/integration/SpyPaymentGateway.java` | `src/test/java/com/codeit/codeittestexample/v7/service/CheckoutServiceTest.java` |
| `v8` | `@WebMvcTest`, MockMvc, 요청 검증, 예외 응답 | `src/main/java/com/codeit/codeittestexample/v8/controller/V8UserController.java`, `src/main/java/com/codeit/codeittestexample/v8/dto/UserRequestDto.java`, `src/main/java/com/codeit/codeittestexample/v8/advice/GlobalExceptionAdvice.java` | `src/test/java/com/codeit/codeittestexample/v8/UserControllerTest.java` |
| `v9` | `@SpringBootTest`, E2E 테스트, HTTP-서비스-DB 연결 | `src/main/java/com/codeit/codeittestexample/v9/controller/UserController.java`, `src/main/java/com/codeit/codeittestexample/v9/service/UserService.java`, `src/main/java/com/codeit/codeittestexample/v9/repository/UserRepository.java` | `src/test/java/com/codeit/codeittestexample/v9/UserE2ETest.java` |
| `tdd` | Red-Green-Refactor, 요구 사항을 테스트로 먼저 추가하기 | `src/main/java/com/codeit/codeittestexample/tdd/PasswordValidator.java` | `src/test/java/com/codeit/codeittestexample/tdd/TddTest.java` |

## v1: 테스트의 가장 기본

### 무엇을 배우는가

- 순수 자바 메서드는 스프링 없이도 쉽게 테스트할 수 있다는 점
- 입력값과 기대값을 비교하는 가장 기본적인 단위 테스트 구조
- `given / when / then` 흐름을 읽는 방법
- JUnit 5의 `@BeforeAll`, `@BeforeEach`, `@AfterEach`, `@AfterAll`

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v1/StampCalculator.java`
  - 정적 메서드를 테스트하는 가장 단순한 예제입니다.
- `src/main/java/com/codeit/codeittestexample/v1/Order.java`
- `src/main/java/com/codeit/codeittestexample/v1/OrderCoffee.java`
- `src/main/java/com/codeit/codeittestexample/v1/Coffee.java`
  - 테스트를 위해 데이터를 조립하는 단순 객체들입니다.
- `src/test/java/com/codeit/codeittestexample/v1/StampCalculatorTest.java`
  - 입력값 준비와 결과 검증 흐름을 읽는 데 가장 좋습니다.
- `src/test/java/com/codeit/codeittestexample/v1/SampleLifeCycleTest.java`
  - 테스트 인스턴스 라이프사이클을 눈으로 확인하기 좋은 파일입니다.

### 여기서 꼭 체크할 것

- 테스트가 스프링 없이도 가능한 이유는 무엇인가?
- `calculateStampCount()`와 `calculateEarnedStampCount()`는 어떤 점에서 테스트 난이도가 다른가?
- `PER_CLASS` 설정 때문에 `counter` 값이 어떻게 유지되는가?

## v2: JPA 엔티티와 제약 조건 테스트

### 무엇을 배우는가

- JPA 엔티티가 데이터베이스 테이블과 어떻게 연결되는지
- `@Column(nullable = false)`, `@UniqueConstraint`, `@Check` 같은 제약 조건
- `@DataJpaTest`가 리포지토리 테스트에서 왜 자주 쓰이는지
- 저장 성공/실패를 테스트로 검증하는 방법

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v2/product/Product.java`
  - `price >= 0` 체크 조건과 `name`의 null 금지 조건이 핵심입니다.
- `src/main/java/com/codeit/codeittestexample/v2/product/ProductRepository.java`
  - `findByNameContaining` 파생 쿼리를 확인할 수 있습니다.
- `src/test/java/com/codeit/codeittestexample/v2/product/ProductRepositoryTest.java`
  - 성공 케이스와 실패 케이스를 함께 보여 줍니다.
- `src/main/java/com/codeit/codeittestexample/v2/user/User.java`
  - 이메일 유니크 제약을 확인할 수 있습니다.
- `src/test/java/com/codeit/codeittestexample/v2/user/V3UserRepositoryTest.java`
  - 중복 저장 시 예외가 발생하는 시나리오를 봅니다.

### 여기서 꼭 체크할 것

- 검증 로직을 자바 코드에서 하지 않아도 DB 제약 조건만으로 막을 수 있는 것은 무엇인가?
- 저장 실패 테스트는 왜 `assertThatThrownBy` 또는 `assertThrows`로 작성하는가?
- `@DataJpaTest`는 전체 애플리케이션을 띄우는 것과 무엇이 다른가?

## v3: 쿼리 메서드와 JPQL

### 무엇을 배우는가

- 스프링 데이터 JPA의 메서드명 기반 파생 쿼리
- enum 필드와 날짜/금액 조건을 조합한 조회
- `@Query`를 사용한 JPQL 직접 작성
- `Optional`을 조회 결과에 사용하는 방식

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v3/order/CustomerOrder.java`
  - `OrderStatus`, `createdAt`, `totalAmount` 필드가 조회 조건의 대상입니다.
- `src/main/java/com/codeit/codeittestexample/v3/order/OrderRepository.java`
  - 긴 메서드명이 어떻게 조회 조건으로 번역되는지 읽어 보세요.
- `src/test/java/com/codeit/codeittestexample/v3/order/OrderRepositoryTest.java`
  - 메서드명이 실제 쿼리 역할을 하는지 확인합니다.
- `src/main/java/com/codeit/codeittestexample/v3/user/V3UserRepository.java`
  - `@Query`와 `@Param` 사용법이 핵심입니다.
- `src/test/java/com/codeit/codeittestexample/v3/user/V3UserRepositoryTest.java`
  - JPQL 기반 조회가 의도대로 동작하는지 검증합니다.

### 여기서 꼭 체크할 것

- 파생 쿼리는 언제 편하고, 언제 너무 길어질 수 있는가?
- `@Query`는 파생 쿼리보다 어떤 점에서 명확한가?
- enum을 `STRING`으로 저장하는 이유는 무엇일까?

## v4: 서비스 계층과 Mockito

### 무엇을 배우는가

- 서비스 계층이 리포지토리와 외부 컴포넌트를 어떻게 조합하는지
- Mockito의 `@Mock`, `@InjectMocks`, `when`, `verify`
- "값 검증"뿐 아니라 "호출 여부 검증"도 테스트 대상이라는 점
- 예외 발생 시 특정 협력 객체가 호출되지 않아야 한다는 검증

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v4/UserService.java`
  - 중복 이메일 체크, 저장, 이메일 발송의 흐름이 모두 들어 있습니다.
- `src/main/java/com/codeit/codeittestexample/v4/UserRepository.java`
- `src/main/java/com/codeit/codeittestexample/v4/EmailSender.java`
  - 서비스가 의존하는 협력 객체가 무엇인지 확인할 수 있습니다.
- `src/test/java/com/codeit/codeittestexample/v4/UserServiceTest.java`
  - 이 버전의 핵심 파일입니다.

### 여기서 꼭 체크할 것

- 왜 `UserService` 테스트에서 실제 DB를 쓰지 않는가?
- `when(...).thenReturn(...)`은 어떤 상황을 가짜로 만드는가?
- `verify(emailSender, times(1))`와 `verify(emailSender, never())`는 각각 무엇을 보장하는가?
- "회원 가입 성공"과 "회원 가입 실패" 테스트에서 검증 포인트가 어떻게 달라지는가?

## v5: 도메인 규칙과 서비스 테스트

### 무엇을 배우는가

- 도메인 객체가 스스로 규칙을 검증하게 만드는 방식
- 서비스는 흐름을 조립하고, 세부 규칙은 도메인 객체에 위임하는 구조
- 포인트 충전/사용 규칙 테스트
- 잔액 부족, 한도 초과, 잘못된 입력 같은 예외 시나리오 테스트

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v5/entity/PointAccount.java`
  - 이 버전에서 가장 중요합니다.
  - 포인트 규칙이 이 클래스 안에 모여 있습니다.
- `src/main/java/com/codeit/codeittestexample/v5/service/PointService.java`
  - 계정 조회, 생성, 저장 흐름을 담당합니다.
- `src/main/java/com/codeit/codeittestexample/v5/repository/PointAccountRepository.java`
  - 서비스가 의존하는 저장소 인터페이스입니다.
- `src/test/java/com/codeit/codeittestexample/v5/service/PointServiceTest.java`
  - 성공/실패 시나리오를 가장 체계적으로 보여 줍니다.

### 여기서 꼭 체크할 것

- `PointService`가 직접 금액 검증을 하지 않고 `PointAccount`에 위임하는 이유는 무엇인가?
- "계정이 없으면 새로 만든다"는 정책은 충전과 사용에서 왜 다르게 처리되는가?
- 예외 테스트는 어떤 비즈니스 규칙을 문서 역할까지 하고 있는가?

## v6: 트랜잭션과 포인트 이력 저장

### 무엇을 배우는가

- 포인트 차감과 이력 저장을 하나의 트랜잭션으로 묶는 방법
- 예외가 발생했을 때 변경 사항이 롤백되는지 검증하는 방법
- 실제 리포지토리와 목 객체를 함께 사용하는 서비스 테스트 구조

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v6/entity/PointAccount.java`
  - 포인트 계정 잔액이 실제로 줄어드는 주체입니다.
- `src/main/java/com/codeit/codeittestexample/v6/entity/PointHistory.java`
  - 사용 전/사용 금액/사용 후 금액을 기록하는 이력 엔티티입니다.
- `src/main/java/com/codeit/codeittestexample/v6/service/PointHistoryService.java`
  - 잔액 차감과 이력 저장을 한 번에 처리합니다.
- `src/main/java/com/codeit/codeittestexample/v6/repository/V6PointAccountRepository.java`
- `src/main/java/com/codeit/codeittestexample/v6/repository/PointHistoryRepository.java`
- `src/test/java/com/codeit/codeittestexample/v6/service/PointHistoryServiceTest.java`
  - 성공 시 커밋, 실패 시 롤백을 가장 직접적으로 보여 줍니다.

### 여기서 꼭 체크할 것

- `@Transactional`이 붙은 메서드 안에서 어떤 작업들이 하나의 단위로 묶이는가?
- 왜 `PointHistoryRepository`만 목으로 바꾸고 `V6PointAccountRepository`는 실제로 사용하는가?
- 이력 저장이 실패했을 때 잔액 차감이 함께 취소되어야 하는 이유는 무엇인가?

## v7: Spy 객체로 외부 연동 흐름 검증하기

### 무엇을 배우는가

- 외부 결제 시스템을 직접 호출하지 않고 스파이 객체로 대체하는 방법
- "값 검증"뿐 아니라 "몇 번 호출되었는가"도 테스트할 수 있다는 점
- 외부 시스템 예외를 서비스 계층에서 다른 예외로 전환하는 방식

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v7/service/CheckoutService.java`
  - 결제 금액 검증, 승인, 캡처 흐름을 모두 담고 있습니다.
- `src/main/java/com/codeit/codeittestexample/v7/integration/PaymentGateway.java`
  - 외부 연동을 추상화한 인터페이스입니다.
- `src/main/java/com/codeit/codeittestexample/v7/integration/SpyPaymentGateway.java`
  - 호출 기록을 남기는 테스트 더블입니다.
- `src/test/java/com/codeit/codeittestexample/v7/service/CheckoutServiceTest.java`
  - 성공, 잘못된 입력, 인증 실패 시나리오를 한 번에 읽을 수 있습니다.

### 여기서 꼭 체크할 것

- 왜 이 버전은 Mockito 대신 직접 만든 `SpyPaymentGateway`를 사용하는가?
- `pay()` 메서드는 어떤 경우에 `IllegalArgumentException`과 `NoSuchElementException`을 각각 던지는가?
- 호출 횟수 검증은 단순 결과값 검증과 무엇이 다른가?

## v8: 웹 계층과 MockMvc

### 무엇을 배우는가

- 컨트롤러 요청 매핑과 JSON 응답 검증 방법
- `@WebMvcTest`로 웹 계층만 가볍게 띄우는 방식
- Bean Validation과 예외 응답 포맷 테스트
- 서비스 빈을 목으로 대체하고 컨트롤러의 책임만 검증하는 방법

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v8/controller/V8UserController.java`
  - `GET /api/users/{id}`, `POST /api/users` 엔드포인트가 있습니다.
- `src/main/java/com/codeit/codeittestexample/v8/dto/UserRequestDto.java`
  - 입력값 검증 규칙이 모여 있습니다.
- `src/main/java/com/codeit/codeittestexample/v8/dto/UserResponseDto.java`
  - 응답 DTO 구조를 보여 줍니다.
- `src/main/java/com/codeit/codeittestexample/v8/advice/GlobalExceptionAdvice.java`
  - 검증 예외를 공통 에러 응답으로 변환합니다.
- `src/test/java/com/codeit/codeittestexample/v8/UserControllerTest.java`
  - 상태 코드, 응답 본문, 검증 실패를 모두 확인할 수 있습니다.

### 여기서 꼭 체크할 것

- `@WebMvcTest`는 왜 서비스 전체 구현보다 컨트롤러 매핑 확인에 적합한가?
- `@MockitoBean`으로 서비스 빈을 바꾸면 무엇이 단순해지는가?
- 입력값 검증 실패와 경로 변수 검증 실패는 각각 어떤 400 응답을 만드는가?

## v9: 전체 흐름을 확인하는 E2E 테스트

### 무엇을 배우는가

- `@SpringBootTest`로 실제 애플리케이션 흐름을 끝까지 검증하는 방법
- HTTP 요청 이후 서비스와 리포지토리, DB 저장이 모두 연결되는 구조
- "생성 후 조회" 같은 사용자 시나리오 중심 테스트 작성 방식

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v9/controller/UserController.java`
  - 사용자 등록과 단건 조회 엔드포인트를 제공합니다.
- `src/main/java/com/codeit/codeittestexample/v9/service/UserService.java`
  - 중복 이메일 체크와 사용자 조회 로직이 있습니다.
- `src/main/java/com/codeit/codeittestexample/v9/repository/UserRepository.java`
  - 실제 DB 조회를 담당합니다.
- `src/test/java/com/codeit/codeittestexample/v9/UserE2ETest.java`
  - 등록한 사용자를 다시 조회하는 시나리오를 한 번에 검증합니다.

### 여기서 꼭 체크할 것

- v8의 웹 계층 테스트와 v9의 E2E 테스트는 무엇이 다른가?
- E2E 테스트는 느릴 수 있는데도 왜 꼭 필요한가?
- 생성 응답에서 받은 ID를 이어서 조회에 사용하는 방식은 어떤 사용자 흐름을 그대로 반영하는가?

## tdd: 테스트를 먼저 쓰며 요구 사항 키우기

### 무엇을 배우는가

- 가장 작은 테스트부터 시작하는 TDD 흐름
- 처음에는 "메서드가 실행된다"는 수준의 작은 성공부터 확인하는 방식
- 요구 사항이 늘어날수록 실패 테스트를 먼저 추가하고 구현을 보강하는 사고 방식

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/tdd/PasswordValidator.java`
  - 규칙이 단계적으로 추가되는 학습용 구현입니다.
- `src/test/java/com/codeit/codeittestexample/tdd/TddTest.java`
  - 실행 가능 여부, 특수문자 예외, 앞으로 추가할 규칙의 힌트가 들어 있습니다.

### 여기서 꼭 체크할 것

- 첫 번째 테스트는 왜 "정답 검증"보다 "예외 없이 실행되는가"에 집중하는가?
- 특수문자 규칙은 어떤 실패 테스트로 문서화되고 있는가?
- 파일 아래쪽 TODO 주석을 다음 TDD 사이클의 테스트로 바꾼다면 어떤 순서가 좋을까?

## 학생용 복습 포인트

### 1. 테스트 종류를 구분해 보기

- `v1`, `tdd`: 순수 단위 테스트
- `v2`, `v3`: JPA 슬라이스 테스트
- `v4`, `v5`: Mockito 기반 서비스 단위 테스트
- `v6`: 트랜잭션과 롤백을 포함한 서비스 통합 테스트
- `v7`: Spy 기반 서비스 단위 테스트
- `v8`: 웹 계층 슬라이스 테스트
- `v9`: E2E 테스트

### 2. "무엇을 검증하는 테스트인지" 한 문장으로 요약해 보기

각 테스트 메서드를 읽을 때 아래 질문으로 요약해 보세요.

- 이 테스트는 성공 케이스인가, 실패 케이스인가?
- 무엇을 준비했고 어떤 메서드를 호출했는가?
- 마지막에 무엇을 검증했는가?
- 협력 객체는 진짜인가, 목/스파이인가?
- 이 테스트는 "단일 메서드 규칙"을 보는가, "HTTP 요청 전체 흐름"을 보는가?

### 3. 설계 관점에서 비교해 보기

- `v1`과 `tdd`는 둘 다 단순한 단위 테스트인데, 접근 방식은 왜 다른가?
- `v2`, `v3`는 왜 DB와 매핑이 중요해지는가?
- `v4`, `v5`, `v7`은 왜 협력 객체를 가짜로 대체하는가?
- `v6`는 왜 여러 저장 작업을 하나의 트랜잭션으로 묶어야 하는가?
- `v8`은 왜 웹 계층만 따로 떼어 검증하는가?
- `v9`는 왜 느려도 전체 흐름 테스트가 필요한가?

## 추천 복습 루틴

1. 먼저 각 버전의 테스트 파일만 읽고 "무엇을 검증하는지" 스스로 말해 봅니다.
2. 그다음 메인 코드를 열어 테스트가 어떤 코드를 겨냥하는지 연결합니다.
3. `v8`과 `v9`를 비교하면서 "웹 계층 테스트"와 "전체 흐름 테스트"의 차이를 정리해 봅니다.
4. `tdd`에서는 TODO 주석을 보고 다음 실패 테스트를 직접 한 줄씩 적어 봅니다.
5. 마지막으로 "이 테스트가 없다면 어떤 버그를 놓칠 수 있을까?"를 생각해 봅니다.

## 참고

- 현재 프로젝트에는 `v2.user.UserRepository`와 `v4.UserRepository`가 함께 존재해서 전체 스프링 컨텍스트를 한 번에 띄우는 테스트에서는 빈 이름 충돌이 발생할 수 있습니다.
- 이 프로젝트의 핵심은 "각 버전별 테스트 개념 학습"이므로, 우선은 버전별 코드와 테스트 의도를 읽는 데 집중하는 것을 추천합니다.
