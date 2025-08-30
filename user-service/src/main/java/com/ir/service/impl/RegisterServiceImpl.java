package com.ir.service.impl;

import com.ir.exceptions.UserAlreadyExistException;
import com.ir.model.user.User;
import com.ir.model.user.dto.request.RegisterRequest;
import com.ir.model.user.entity.UserEntity;
import com.ir.model.user.mapper.RegisterRequestToUserEntityMapper;
import com.ir.model.user.mapper.UserEntityToUserMapper;
import com.ir.repository.UserRepository;
import com.ir.service.RegisterService;
import com.ir.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final RegisterRequestToUserEntityMapper registerRequestToUserEntityMapper;

    @Autowired
    private UserEntityToUserMapper userEntityToUserMapper;



    @Override
    public User registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistException("The email is already used for another admin : " + request.getEmail());
        }

        final UserEntity userEntityToBeSave = registerRequestToUserEntityMapper.mapForSaving(request);

        userEntityToBeSave.setPassword(passwordEncoder.encode(request.getPassword()));

        UserEntity savedUserEntity = userRepository.save(userEntityToBeSave);

        return userEntityToUserMapper.map(savedUserEntity);
    }



}
