package com.ir.service.impl;

import com.ir.exceptions.UserNotFoundException;
import com.ir.model.user.User;
import com.ir.model.user.dto.request.UserUpdateRequest;
import com.ir.model.user.entity.UserEntity;
import com.ir.model.user.enums.TokenClaims;
import com.ir.model.user.mapper.UserEntityToUserMapper;
import com.ir.repository.UserRepository;
import com.ir.service.TokenService;
import com.ir.service.UserUpdateService;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserUpdateServiceImpl implements UserUpdateService {

    private final UserRepository userRepository;

    private final TokenService tokenService;
    private final UserEntityToUserMapper userEntityToUserMapper;

    @Override
    public User updateUser(String jwt, UserUpdateRequest request) {

        String email = tokenService.getPayload(jwt).get(TokenClaims.USER_EMAIL.getValue(), String.class);
        System.out.println("email : " + email);
        UserEntity userEntity = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("user not found"));

        userEntity.setFirstName(request.getFirstName());
        userEntity.setLastName(request.getLastName());
        userEntity.setPhoneNumber(request.getPhoneNumber());

        userRepository.save(userEntity);

        return userEntityToUserMapper.map(userEntity);
    }
}
