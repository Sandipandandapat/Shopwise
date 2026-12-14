package com.shopwise.auth_service.mapper;

import com.shopwise.auth_service.dto.UserResDto;
import com.shopwise.auth_service.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    UserResDto toUserResDto(User user);
}
