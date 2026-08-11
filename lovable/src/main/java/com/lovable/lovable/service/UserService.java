package com.lovable.lovable.service;

import com.lovable.lovable.dto.Auth.UserProfile;

public interface UserService {
    UserProfile getProfile(long id);
}
