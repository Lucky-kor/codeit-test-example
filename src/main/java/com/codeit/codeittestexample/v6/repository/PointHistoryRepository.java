package com.codeit.codeittestexample.v6.repository;

import com.codeit.codeittestexample.v6.entity.PointHistory;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * {@link PointHistory} 엔티티의 기본 CRUD 기능을 제공하는 리포지토리다.
 */
public interface PointHistoryRepository extends JpaRepository<PointHistory, Long> {
}
