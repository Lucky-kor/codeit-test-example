package com.codeit.codeittestexample.tdd;

/**
 * TDD 실습에서 점진적으로 규칙을 추가해 가는 비밀번호 검증기다.
 *
 * <p>처음에는 "메서드가 실행되는가"만 확인하고, 이후 테스트를 추가하면서
 * 특수문자 검증 같은 요구 사항을 한 단계씩 구현해 나가는 흐름을 보여 준다.
 */
public class PasswordValidator {

    /**
     * 첫 번째 TDD 사이클에서 "호출이 가능하다"는 가장 작은 요구만 담은 메서드다.
     *
     * @param password 검증할 비밀번호
     */
    public void validate(String password) {
    };

    /**
     * 두 번째 TDD 사이클에서 특수문자 포함 여부를 검증하는 메서드다.
     *
     * <p>메서드 이름이 다른 이유는 학습용으로 규칙이 추가되는 변화를
     * 단계별로 비교하기 쉽게 남겨 두기 위해서다.
     *
     * @param password 검증할 비밀번호
     * @throws IllegalArgumentException 특수문자가 하나도 없으면 발생한다
     */
    public void validate2(String password) {
        String str = "qwertyuiopasdfghjklzxcvbnm1234567890";
        boolean containsSpecialChars = false;
        for(char c : password.toCharArray()) {
            if(str.indexOf(c) == -1) containsSpecialChars = true;
        }
        if(!containsSpecialChars) throw new IllegalArgumentException("특수문자가 없습니다.");
    };
}
