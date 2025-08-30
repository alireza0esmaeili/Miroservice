package com.ir.service.impl;

import com.ir.exceptions.UserNotFoundException;
import com.ir.exceptions.UserStatusNotValidException;
import com.ir.model.user.Token;
import com.ir.model.user.dto.request.TokenRefreshRequest;
import com.ir.model.user.entity.UserEntity;
import com.ir.model.user.enums.TokenClaims;
import com.ir.model.user.enums.UserStatus;
import com.ir.repository.UserRepository;
import com.ir.service.RefreshTokenService;
import com.ir.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final TokenService tokenService;

    private final UserRepository userRepository;

    @Override
    public Token refreshToken(TokenRefreshRequest tokenRefreshRequest) {

            tokenService.verifyAndValidate(tokenRefreshRequest.getRefreshToken());

            final String adminId = tokenService
                    .getPayload(tokenRefreshRequest.getRefreshToken())
                    .get(TokenClaims.USER_ID.getValue())
                    .toString();


            final UserEntity userEntityFromDB = userRepository
                    .findById(adminId)
                    .orElseThrow(UserNotFoundException::new);

            this.validateUserStatus(userEntityFromDB);

            return tokenService.generateToken(userEntityFromDB.getClaims(), tokenRefreshRequest.getRefreshToken());
    }

    private void validateUserStatus(final UserEntity userEntity) {
        if (!(UserStatus.ACTIVE.equals(userEntity.getUserStatus()))) {
            throw new UserStatusNotValidException("UserStatus = " + userEntity.getUserStatus());
        }
    }
}
