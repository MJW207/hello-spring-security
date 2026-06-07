package kr.ac.hansung.repository;

import kr.ac.hansung.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // @Query: JPQL LIKE 검색 + Pageable 자동 적용
    @Query("SELECT p FROM Product p WHERE p.name LIKE %:keyword%")
    Page<Product> findByNameContaining(@Param("keyword") String keyword,
                                       Pageable pageable);

    // 재고가 특정 수량과 일치하는 상품 수 (관리자 대시보드의 '재고 없는 상품' 카운트)
    long countByStockEquals(int stock);
}

