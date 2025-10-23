package com.myerp.myerp.repository;

import com.myerp.myerp.entity.employeeEntity;
import com.myerp.myerp.entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface employeeRepository extends JpaRepository<employeeEntity,Long> {

    Optional<employeeEntity> findByEmail(String email);

    //檢查員編是否存在
    boolean existsByEmployeeNumber(String employeeNumber);


    boolean existsByEmail(String email);
}
