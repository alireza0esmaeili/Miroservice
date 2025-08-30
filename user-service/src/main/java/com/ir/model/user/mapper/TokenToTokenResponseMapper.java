package com.ir.model.user.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.user.Token;
import com.ir.model.user.dto.request.RegisterRequest;
import com.ir.model.user.dto.response.TokenResponse;
import com.ir.model.user.entity.UserEntity;
import com.ir.model.user.enums.UserType;
import org.mapstruct.Mapper;
import org.mapstruct.Named;


@Mapper(componentModel = "spring")
public interface TokenToTokenResponseMapper extends BaseMapper<Token, TokenResponse> {


//    @Override
//    TokenResponse map(Token source);


    @Named("tokenToTokenResponse")
    default TokenResponse tokenToTokenResponse(Token token){


        return TokenResponse.builder()
                .accessToken(token.getAccessToken())
                .accessTokenExpiresAt(token.getAccessTokenExpiresAt())
                .refreshToken(token.getRefreshToken())
                .build();
    }



//    static TokenToTokenResponseMapper initialize(){
//        return Mappers.getMapper(TokenToTokenResponseMapper.class);
//    }

}
