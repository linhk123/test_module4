package com.test_modul4.repository;

import com.test_modul4.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IProductRepository extends JpaRepository<Product, Integer> {
    @Query("SELECT p FROM Product p WHERE " +
            "(:name IS NULL OR p.name LIKE %:name%) AND " +
            "(:price IS NULL OR p.price >= :price) AND " +
            "(:typeId IS NULL OR p.id_loai_sp.id = :typeId)")
    Page<Product> search(@Param("name") String name,
                         @Param("price") Double price,
                         @Param("typeId") Integer typeId,
                         Pageable pageable);
}
