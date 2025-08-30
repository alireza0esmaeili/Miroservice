package com.ir.model.user.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.user.User;
import com.ir.model.user.entity.UserEntity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface UserEntityToUserMapper extends BaseMapper<UserEntity, User> {

    @Override
    User map(UserEntity source);


//    static UserEntityToUserMapper initialize(){
//        return Mappers.getMapper(UserEntityToUserMapper.class);
//    }
}
