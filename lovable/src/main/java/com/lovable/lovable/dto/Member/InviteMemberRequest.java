package com.lovable.lovable.dto.Member;

import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;

public record InviteMemberRequest(
        ProjectMemberRole role,
        Long inviteeUserId) {
}
