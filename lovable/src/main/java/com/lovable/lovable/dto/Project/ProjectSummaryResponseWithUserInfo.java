package com.lovable.lovable.dto.Project;

import com.lovable.lovable.dto.Auth.UserProfile;

import java.time.Instant;

public record ProjectSummaryResponseWithUserInfo (String name, Instant createdAt, Instant updatedAt, UserProfile userProfile){
}
