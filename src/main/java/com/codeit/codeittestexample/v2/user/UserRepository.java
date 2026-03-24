package com.codeit.codeittestexample.v2.user;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * {@link User} 엔티티의 기본 CRUD 기능을 제공하는 리포지토리다.
 */
public interface UserRepository extends JpaRepository<User, Long> {
}
