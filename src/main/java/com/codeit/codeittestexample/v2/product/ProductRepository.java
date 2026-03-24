package com.codeit.codeittestexample.v2.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * {@link Product} 엔티티를 다루는 스프링 데이터 JPA 리포지토리다.
 *
 * <p>파생 쿼리 메서드가 이름 일부 검색을 어떻게 표현하는지 학습하는 데 사용된다.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * 이름에 특정 문자열이 포함된 상품 목록을 조회한다.
     *
     * @param name 상품명에서 찾을 부분 문자열
     * @return 이름에 해당 문자열이 포함된 상품 목록
     */
    List<Product> findByNameContaining(String name);
}
