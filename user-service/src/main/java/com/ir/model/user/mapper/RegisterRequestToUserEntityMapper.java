package com.ir.model.user.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.user.dto.request.RegisterRequest;
import com.ir.model.user.entity.UserEntity;
import com.ir.model.user.enums.UserType;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface RegisterRequestToUserEntityMapper extends BaseMapper<RegisterRequest, UserEntity> {



    @Named("mapForSaving")
    default UserEntity mapForSaving(RegisterRequest userRegisterRequest){

        UserType userType = "admin".equalsIgnoreCase(userRegisterRequest.getRole()) ? UserType.ADMIN : UserType.USER;

        return UserEntity.builder()

                .email(userRegisterRequest.getEmail())
                .firstName(userRegisterRequest.getFirstName())
                .lastName(userRegisterRequest.getLastName())
                .phoneNumber(userRegisterRequest.getPhoneNumber())
                .userType(userType)
                .build();
    }


//    static RegisterRequestToUserEntityMapper initialize() {
//        return Mappers.getMapper(RegisterRequestToUserEntityMapper.class);
//    }


}
