package com.lovable.lovable.service;

import com.lovable.lovable.dto.Member.InviteMemberRequest;
import com.lovable.lovable.dto.Member.MemberResponse;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getAllMemberByProjectId(Long projectId,Long userId);

    MemberResponse addMemberByProjectId(Long projectId, Long userId, InviteMemberRequest inviteMemberRequest);

    MemberResponse changeTheRoleOfMemberByID(Long projectId, Long userId, Long memberId, InviteMemberRequest inviteMemberRequest);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
