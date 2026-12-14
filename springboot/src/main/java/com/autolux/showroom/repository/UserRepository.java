package com.autolux.showroom.repository;

import com.autolux.showroom.entity.UserAccount;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserAccount, Integer> {
    Optional<UserAccount> findFirstByUsernameIgnoreCaseAndStatus(String username, String status);
}
