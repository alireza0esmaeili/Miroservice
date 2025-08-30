package com.ir.model.user.mapper;

import com.ir.model.common.mapper.BaseMapper;
import com.ir.model.user.User;
import com.ir.model.user.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserToUserEntityMapper extends BaseMapper<User, UserEntity> {

    @Override
    UserEntity map(User source);

//    static UserToUserEntityMapper initialize(){
//
//        return Mappers.getMapper(UserToUserEntityMapper.class);
//    }
}
