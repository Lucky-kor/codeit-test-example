/**
 * 상속 기반 테스트 대역을 설명하기 위해 남겨 둔 참고용 스케치다.
 *
 * <p>현재 프로젝트는 Mockito를 사용하는 방향으로 테스트가 작성되어 있어 실제 구현 클래스는 제공하지 않는다.
 * 다만 학생들이 "상속을 이용해 일부 메서드를 대체하는 방식"도 있었다는 점을 비교해 볼 수 있도록
 * 아래와 같은 형태의 구조를 참고용으로 남겨 두었다.
 *
 * <pre>{@code
 * public class MockUserService extends UserService {
 *     public MockUserService(UserRepository userRepository) {
 *         super(userRepository);
 *     }
 *
 *     @Override
 *     public User createUser(User user) {
 *         return null;
 *     }
 * }
 * }</pre>
 */
