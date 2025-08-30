package com.ir.controller;

import com.ir.model.common.dto.response.CustomResponse;
import com.ir.model.user.Token;
import com.ir.model.user.User;
import com.ir.model.user.dto.request.*;
import com.ir.model.user.dto.response.TokenResponse;
import com.ir.model.user.mapper.TokenToTokenResponseMapper;
import com.ir.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final RegisterService registerService;

    private final UserLoginService loginService;

    private final TokenToTokenResponseMapper tokenToTokenResponseMapper;

    private final TokenService tokenService;

    private final RefreshTokenService refreshTokenService;

    private final LogoutService logoutService;

    private final UserUpdateService updateUserService;

    @PostMapping("/register")
    public CustomResponse<User> registerUser(@RequestBody @Validated RegisterRequest request){

        log.info("UserController | registerUser");
        User response = registerService.registerUser(request);
        return CustomResponse.successOf(response);
    }

    @PostMapping("/login")
    public CustomResponse<TokenResponse> loginUser(@RequestBody @Valid LoginRequest request){

        log.info("UserController | loginUser");
        Token token = loginService.userLogin(request);
        TokenResponse response = tokenToTokenResponseMapper.tokenToTokenResponse(token);
        return CustomResponse.successOf(response);
    }

    @PutMapping("/update")
    public CustomResponse<User> updateUser(@RequestHeader("Authorization") String jwt, @RequestBody @Validated UserUpdateRequest request){

        log.info("UserController | updateUser");
        User response = updateUserService.updateUser(jwt.substring(7), request);
        return CustomResponse.successOf(response);
    }


    @PostMapping("/validate-token")
    public ResponseEntity<Void> validateToken(@RequestParam String token){

        log.info("UserController | validateToken");
        tokenService.verifyAndValidate(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/refresh-token")
    public CustomResponse<TokenResponse> refreshToken(@RequestBody @Valid TokenRefreshRequest request){

        log.info("UserController | refreshToken");
        Token token = refreshTokenService.refreshToken(request);
        TokenResponse response = tokenToTokenResponseMapper.tokenToTokenResponse(token);
        return CustomResponse.successOf(response);
    }

    @PostMapping("/logout")
    public CustomResponse<Void> logout(@RequestBody @Valid TokenInvalidateRequest request){

        log.info("UserController | logout");
        logoutService.logout(request);
        return CustomResponse.SUCCESS;
    }

    @GetMapping("/authenticate")
    public ResponseEntity<UsernamePasswordAuthenticationToken> getAuthentication(@RequestParam String token) {
        UsernamePasswordAuthenticationToken authentication = tokenService.getAuthentication(token);
        return ResponseEntity.ok(authentication);
    }


}
