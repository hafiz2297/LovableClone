package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Auth.SignUpResponse;
import com.lovable.lovable.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-09-13T17:48:39+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public SignUpResponse userToSignResponse(User user) {
        if ( user == null ) {
            return null;
        }

        String name = null;
        String email = null;

        name = user.getName();
        email = user.getEmail();

        String token = null;

        SignUpResponse signUpResponse = new SignUpResponse( name, email, token );

        return signUpResponse;
    }
}
