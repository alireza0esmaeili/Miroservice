package com.ir.repository;

import com.ir.model.user.entity.InvalidTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InvalidTokenRepository extends JpaRepository<InvalidTokenEntity, String> {


    Optional<InvalidTokenEntity> findByTokenId(String tokenId);
}
