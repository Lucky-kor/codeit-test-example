package com.codeit.codeittestexample.v2.product;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * {@link ProductRepository}의 저장/조회 동작과 DB 제약 조건을 검증하는 테스트다.
 *
 * <p>{@code @DataJpaTest}를 사용해 JPA 매핑, 파생 쿼리, 제약 조건 위반 시나리오에 집중한다.
 */
@DataJpaTest
class ProductRepositoryTest {

    /**
     * 테스트 대상 상품 리포지토리다.
     */
    @Autowired
    private ProductRepository productRepository;

    /**
     * 정상 상품은 제약 조건을 통과해 영속화되는지 검증한다.
     */
    @Test
    @DisplayName("정상적인 상품 정보를 저장하면 DB에 영속됩니다.")
    void findByNameContaining() {
        // given
        Product product = new Product("Mechanical Keyboard", 99000);

        // when
        Product savedProduct = productRepository.save(product);

        // then
        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.getId()).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("Mechanical Keyboard");
        assertThat(savedProduct.getPrice()).isEqualTo(99000);
    }

    /**
     * 음수 가격은 DB 체크 제약 조건에 의해 저장되지 않는지 검증한다.
     */
    @Test
    @DisplayName("가격이 음수일 경우 저장이 되지 않습니다.")
    void suould_throwException_when_priceIsNegative() {
        // given
        Product product = new Product("Faulty Item", -5000);

        // when, then
        assertThatThrownBy(() -> productRepository.save(product))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    /**
     * 이름이 없으면 {@code nullable = false} 제약 때문에 저장이 실패하는지 검증한다.
     */
    @Test
    @DisplayName("이름이 null이면 저장이 불가능하다")
    void should_fail_when_nameIsNull() {
        // given
        Product product = new Product(null, 25000);

        // when, then
        assertThatThrownBy(() -> productRepository.save(product))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    /**
     * 이름 일부 검색 메서드가 키워드에 맞는 상품만 반환하는지 검증한다.
     */
    @Test
    @DisplayName("Mouse가 포함된 상품을 2개 저장하고 검색하면 2개의 상품을 반환해야 합니다.")
    void should_returnProducts_containingKeyword() {
        // given
        productRepository.save(new Product("Mechanical Keyboard", 99000));
        productRepository.save(new Product("Wired Mouse", 25000));
        productRepository.save(new Product("Bluetooth Mouse", 18000));

        // when
        List<Product> result = productRepository.findByNameContaining("Mouse");

        // then
        assertThat(result.size()).isEqualTo(2);
    }
}
