package com.ir.repository;

import com.ir.model.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, String> {



    boolean existsByEmail(String email);

    Optional<UserEntity> findByEmail(String email);

}
