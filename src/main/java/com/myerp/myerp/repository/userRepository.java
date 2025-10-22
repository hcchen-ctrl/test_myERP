package com.myerp.myerp.repository;

import com.myerp.myerp.entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface userRepository extends JpaRepository<userEntity,Long> {
    // 根據 email 查詢用戶
    Optional<userEntity> findByEmail(String email);

    // 檢查 email 是否存在
    boolean existsByEmail(String email);

    // 檢查 username 是否存在
    boolean existsByUsername(String username);
}
