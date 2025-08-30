package com.ir.service.impl;

import com.ir.exceptions.TokenAlreadyInvalidatedException;
import com.ir.model.user.entity.InvalidTokenEntity;
import com.ir.repository.InvalidTokenRepository;
import com.ir.service.InvalidTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class InvalidTokenServiceImpl implements InvalidTokenService {

    @Autowired
    private InvalidTokenRepository invalidTokenRepository;


    @Override
    public void invalidateTokens(Set<String> tokenIds) {

        final Set<InvalidTokenEntity> enocaInvalidTokenEntities = tokenIds.stream()
                .map(tokenId -> InvalidTokenEntity.builder()
                        .tokenId(tokenId)
                        .build()
                ).collect(Collectors.toSet());

        invalidTokenRepository.saveAll(enocaInvalidTokenEntities);

    }

    @Override
    public void checkForInvalidityOfToken(String tokenId) {

        boolean isTokenInvalid = invalidTokenRepository.findByTokenId(tokenId).isPresent();

        if (isTokenInvalid) throw new TokenAlreadyInvalidatedException(tokenId);
    }
}
