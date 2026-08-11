package com.lovable.lovable.dto.Member;

import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;

import java.time.Instant;

public record MemberResponse(Long userId,
                             String email,
                             String name,
                             String avatarUrl,
                             ProjectMemberRole role,
                             Instant invitedAt) {
}
