package com.techwidhm.springBootApi.repository;

import com.techwidhm.springBootApi.entity.RegisterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegisterRepository extends JpaRepository<RegisterEntity, Long> {

    boolean existsByUserId(Integer user_id);
    boolean existsByUserName(String username);
    Optional<RegisterEntity> findByUserName(String username);
}
