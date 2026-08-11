package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Auth.SignUpResponse;
import com.lovable.lovable.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    SignUpResponse userToSignResponse(User user);

}
