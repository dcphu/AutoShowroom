package com.autolux.showroom.repository;

import com.autolux.showroom.entity.Category;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    List<Category> findAllByOrderByIdAsc();
}
