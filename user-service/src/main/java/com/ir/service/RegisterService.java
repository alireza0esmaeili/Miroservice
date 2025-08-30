package com.ir.service;

import com.ir.model.user.User;
import com.ir.model.user.dto.request.RegisterRequest;

public interface RegisterService {


    User registerUser(RegisterRequest request);
}
