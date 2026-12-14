package com.autolux.showroom.repository;

import com.autolux.showroom.entity.Car;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CarRepository extends JpaRepository<Car, Integer> {

    List<Car> findAllByOrderByIdDesc();

    @Query("SELECT DISTINCT c.brand FROM Car c WHERE c.brand IS NOT NULL AND TRIM(c.brand) <> '' ORDER BY c.brand ASC")
    List<String> findDistinctBrands();

    @Query("""
           SELECT c FROM Car c
           WHERE (:category IS NULL OR :category = '' OR LOWER(:category) = 'all' OR LOWER(c.category) = LOWER(:category))
             AND (:keyword IS NULL OR :keyword = ''
                  OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
                  OR LOWER(c.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
                  OR (:numericId IS NOT NULL AND c.id = :numericId))
           ORDER BY c.id DESC
           """)
    Page<Car> filterPaged(
            @Param("category") String category,
            @Param("keyword") String keyword,
            @Param("numericId") Integer numericId,
            Pageable pageable);
}
