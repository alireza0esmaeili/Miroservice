package com.ir.service.impl;

import com.ir.model.user.dto.request.TokenInvalidateRequest;
import com.ir.service.InvalidTokenService;
import com.ir.service.LogoutService;
import com.ir.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class LogoutServiceImpl implements LogoutService {

    private final TokenService tokenService;

    private final InvalidTokenService invalidTokenService;


    @Override
    public void logout(TokenInvalidateRequest request) {

        tokenService.verifyAndValidate(
                Set.of(
                        request.getAccessToken(),
                        request.getRefreshToken()
                )
        );

        final String accessTokenId = tokenService
                .getPayload(request.getAccessToken())
                .getId();


        invalidTokenService.checkForInvalidityOfToken(accessTokenId);

        final String refreshTokenId = tokenService
                .getPayload(request.getRefreshToken())
                .getId();

        invalidTokenService.checkForInvalidityOfToken(refreshTokenId);


        invalidTokenService.invalidateTokens(
                Set.of(
                        accessTokenId,
                        refreshTokenId
                )
        );

    }
}
