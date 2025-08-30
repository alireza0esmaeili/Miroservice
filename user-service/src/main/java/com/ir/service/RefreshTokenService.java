package com.ir.service;

import com.ir.model.user.Token;
import com.ir.model.user.dto.request.TokenRefreshRequest;

public interface RefreshTokenService {

    Token refreshToken(TokenRefreshRequest tokenRefreshRequest);
}
