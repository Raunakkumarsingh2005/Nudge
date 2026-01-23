package com.nudge.securityservice.repository;

import com.nudge.securityservice.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, UUID> {
    boolean existsByEmail(String email);

    Optional<UserInfo> findByEmail(String email);
}
