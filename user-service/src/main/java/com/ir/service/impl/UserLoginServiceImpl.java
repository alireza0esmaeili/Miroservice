package com.ir.service.impl;

import com.ir.exceptions.PasswordNotValidException;
import com.ir.exceptions.UserNotFoundException;
import com.ir.model.user.Token;
import com.ir.model.user.dto.request.LoginRequest;
import com.ir.model.user.entity.UserEntity;
import com.ir.repository.UserRepository;
import com.ir.service.TokenService;
import com.ir.service.UserLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserLoginServiceImpl implements UserLoginService {


    private final TokenService tokenService;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;



    @Override
    public Token userLogin(LoginRequest request) {

       final UserEntity userEntityFromDB = userRepository
               .findByEmail(request.getEmail())
               .orElseThrow(() -> new UserNotFoundException("Can't find with given email: " + request.getEmail()));

       if (!passwordEncoder.matches(request.getPassword(), userEntityFromDB.getPassword())){

           throw new PasswordNotValidException();
       }

       return tokenService.generateToken(userEntityFromDB.getClaims());

    }
}
