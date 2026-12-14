package com.autolux.showroom.repository;

import com.autolux.showroom.entity.CarImage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarImageRepository extends JpaRepository<CarImage, Integer> {
    List<CarImage> findByCarIdOrderBySortOrderAscIdAsc(Integer carId);
    List<CarImage> findByCarIdInOrderByCarIdAscSortOrderAscIdAsc(List<Integer> carIds);
    void deleteByCarId(Integer carId);
}
