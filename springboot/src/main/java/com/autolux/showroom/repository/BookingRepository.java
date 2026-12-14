package com.autolux.showroom.repository;

import com.autolux.showroom.entity.BookingRequest;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingRequest, Integer> {
    List<BookingRequest> findAllByOrderByIdDesc();
}
