package com.ir.service;

import com.ir.model.user.User;
import com.ir.model.user.dto.request.UserUpdateRequest;

public interface UserUpdateService {


    User updateUser(String jwt, UserUpdateRequest request);

}
