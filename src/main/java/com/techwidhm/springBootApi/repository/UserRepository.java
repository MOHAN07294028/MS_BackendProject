package com.techwidhm.springBootApi.repository;

import com.techwidhm.springBootApi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
