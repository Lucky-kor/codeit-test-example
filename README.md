# Codeit Test Example Study Guide

## 이 프로젝트를 보는 추천 순서

1. `v1`에서 가장 기본적인 단위 테스트와 JUnit 라이프사이클을 익힙니다.
2. `v2`에서 JPA 엔티티 제약 조건과 `@DataJpaTest`를 확인합니다.
3. `v3`에서 파생 쿼리 메서드와 `@Query` 기반 JPQL을 비교합니다.
4. `v4`에서 Mockito를 이용한 서비스 계층 단위 테스트를 학습합니다.
5. `v5`에서 도메인 규칙 검증과 서비스 테스트를 함께 봅니다.
6. `v6`에서 포인트 기능을 DB 엔티티와 리포지토리 구조로 확장하는 방향을 읽어 봅니다.

## 전체 구조 한눈에 보기

| 버전 | 핵심 학습 주제 | 먼저 볼 파일 | 함께 볼 테스트 |
| --- | --- | --- | --- |
| `v1` | 순수 자바 객체, 정적 메서드 테스트, JUnit 라이프사이클 | `src/main/java/com/codeit/codeittestexample/v1/StampCalculator.java` | `src/test/java/com/codeit/codeittestexample/v1/StampCalculatorTest.java`, `src/test/java/com/codeit/codeittestexample/v1/SampleLifeCycleTest.java` |
| `v2` | JPA 엔티티 제약 조건, `@DataJpaTest`, 리포지토리 저장/조회 | `src/main/java/com/codeit/codeittestexample/v2/product/Product.java` | `src/test/java/com/codeit/codeittestexample/v2/product/ProductRepositoryTest.java`, `src/test/java/com/codeit/codeittestexample/v2/user/V3UserRepositoryTest.java` |
| `v3` | 파생 쿼리 메서드, enum 조건 조회, `@Query`와 JPQL | `src/main/java/com/codeit/codeittestexample/v3/order/OrderRepository.java`, `src/main/java/com/codeit/codeittestexample/v3/user/V3UserRepository.java` | `src/test/java/com/codeit/codeittestexample/v3/order/OrderRepositoryTest.java`, `src/test/java/com/codeit/codeittestexample/v3/user/V3UserRepositoryTest.java` |
| `v4` | Mockito 기반 서비스 단위 테스트, 목 객체, 호출 검증 | `src/main/java/com/codeit/codeittestexample/v4/UserService.java` | `src/test/java/com/codeit/codeittestexample/v4/UserServiceTest.java` |
| `v5` | 도메인 규칙 검증, 서비스와 도메인 역할 분리, 예외 시나리오 테스트 | `src/main/java/com/codeit/codeittestexample/v5/entity/PointAccount.java`, `src/main/java/com/codeit/codeittestexample/v5/service/PointService.java` | `src/test/java/com/codeit/codeittestexample/v5/service/PointServiceTest.java` |
| `v6` | 엔티티/리포지토리 확장 구조, 포인트 이력 저장 모델링 | `src/main/java/com/codeit/codeittestexample/v6/entity/PointAccount.java`, `src/main/java/com/codeit/codeittestexample/v6/entity/PointHistory.java` | 현재 별도 테스트 없음 |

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

## v6: DB 저장 구조로 확장하는 방향

### 무엇을 배우는가

- 순수 도메인 모델을 엔티티/리포지토리 구조로 확장하는 방법
- 포인트 잔액과 포인트 이력을 나눠 저장하는 설계
- 기능 구현 전이라도 모델 구조를 먼저 설계할 수 있다는 점

### 중점적으로 볼 파일

- `src/main/java/com/codeit/codeittestexample/v6/entity/PointAccount.java`
  - 포인트 계정 엔티티입니다.
- `src/main/java/com/codeit/codeittestexample/v6/entity/PointHistory.java`
  - 사용 전/사용/사용 후 금액을 기록하는 이력 엔티티입니다.
- `src/main/java/com/codeit/codeittestexample/v6/repository/PointAccountRepository.java`
- `src/main/java/com/codeit/codeittestexample/v6/repository/PointHistoryRepository.java`

### 여기서 꼭 체크할 것

- v5의 도메인 중심 구조가 v6에서는 어떻게 영속화 구조로 바뀌는가?
- 포인트 잔액과 이력을 분리 저장하면 어떤 장점이 있는가?
- 아직 서비스/테스트가 충분히 붙지 않은 상태라면 다음 단계에서 무엇을 먼저 추가해야 할까?

## 학생용 복습 포인트

### 1. 테스트 종류를 구분해 보기

- `v1`: 순수 단위 테스트
- `v2`, `v3`: JPA 슬라이스 테스트
- `v4`, `v5`: Mockito 기반 서비스 단위 테스트
- `v6`: 아직 테스트보다 모델 구조 이해가 우선인 단계

### 2. "무엇을 검증하는 테스트인지" 한 문장으로 요약해 보기

각 테스트 메서드를 읽을 때 아래 질문으로 요약해 보세요.

- 이 테스트는 성공 케이스인가, 실패 케이스인가?
- 무엇을 준비했고 어떤 메서드를 호출했는가?
- 마지막에 무엇을 검증했는가?

### 3. 설계 관점에서 비교해 보기

- `v1`은 왜 가장 단순한가?
- `v2`, `v3`는 왜 DB와 매핑이 중요해지는가?
- `v4`, `v5`는 왜 협력 객체를 가짜로 대체하는가?
- `v6`는 왜 "기능 구현"보다 "모델링"에 더 가까운가?

## 추천 복습 루틴

1. 먼저 각 버전의 테스트 파일만 읽고 "무엇을 검증하는지" 스스로 말해 봅니다.
2. 그다음 메인 코드를 열어 테스트가 어떤 코드를 겨냥하는지 연결합니다.
3. 마지막으로 "이 테스트가 없다면 어떤 버그를 놓칠 수 있을까?"를 생각해 봅니다.

## 참고

- 현재 프로젝트에는 `v2.user.UserRepository`와 `v4.UserRepository`가 함께 존재해서 전체 스프링 컨텍스트를 한 번에 띄우는 테스트에서는 빈 이름 충돌이 발생할 수 있습니다.
- 이 프로젝트의 핵심은 "각 버전별 테스트 개념 학습"이므로, 우선은 버전별 코드와 테스트 의도를 읽는 데 집중하는 것을 추천합니다.
