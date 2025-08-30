package com.ir.service;

import com.ir.model.user.dto.request.TokenInvalidateRequest;

public interface LogoutService {

    void logout(final TokenInvalidateRequest request);

}
