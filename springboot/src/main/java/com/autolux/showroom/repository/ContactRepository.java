package com.autolux.showroom.repository;

import com.autolux.showroom.entity.ContactMessage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<ContactMessage, Integer> {
    List<ContactMessage> findAllByOrderByIdDesc();
}
