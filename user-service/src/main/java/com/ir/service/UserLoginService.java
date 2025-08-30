package com.ir.service;

import com.ir.model.user.Token;
import com.ir.model.user.dto.request.LoginRequest;

public interface UserLoginService {

    Token userLogin(LoginRequest request);
}
