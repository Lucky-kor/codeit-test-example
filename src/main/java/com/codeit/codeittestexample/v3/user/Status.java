package com.codeit.codeittestexample.v3.user;

/**
 * 사용자의 상태를 나타낸다.
 */
public enum Status {

    /**
     * 정상적으로 활동 중인 상태다.
     */
    ACTIVE,

    /**
     * 계정이 비활성화된 상태다.
     */
    INACTIVE,

    /**
     * 제재 등으로 사용이 정지된 상태다.
     */
    SUSPENDED
}
