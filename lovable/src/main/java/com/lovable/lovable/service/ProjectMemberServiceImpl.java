package com.lovable.lovable.service;

import com.lovable.lovable.Repository.ProjectMemberRepo;
import com.lovable.lovable.Repository.ProjectRepo;
import com.lovable.lovable.Repository.UserRepo;
import com.lovable.lovable.dto.Member.InviteMemberRequest;
import com.lovable.lovable.dto.Member.MemberResponse;
import com.lovable.lovable.entity.*;
import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.exceptionHandler.ResourceNotException;
import com.lovable.lovable.mapper.ProjectMemberMapper;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
public class ProjectMemberServiceImpl implements ProjectMemberService{
    ProjectRepo projectRepo;
    UserRepo userRepo;
    ProjectMemberRepo projectMemberRepo;
    ProjectMemberMapper projectMemberMapper;
    @Override
    public List<MemberResponse> getAllMemberByProjectId(Long projectId, Long userId) {
        Project project = getProject(projectId);
        List<MemberResponse> memberResponseList = new ArrayList<>(projectMemberRepo.findByProjectId(projectId).stream().map(
                projectMemberMapper::getMemberResponse
        ).toList());

        return memberResponseList;

    }

    @Override
    public MemberResponse addMemberByProjectId(Long projectId, Long userId, InviteMemberRequest inviteMemberRequest) {
        Project project = getProject(projectId);
        User inviteeUser = userRepo.findById(inviteMemberRequest.inviteeUserId()).orElseThrow();
        if(userId.equals(inviteeUser.getId())){
            throw new RuntimeException("Owner of the project can't be invited again");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(inviteeUser.getId(),projectId);
        if(projectMemberRepo.existsById(projectMemberId)){
            throw new RuntimeException("Already invitee is a member of the project");
        }

        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .role(inviteMemberRequest.role())
                .invitedAt(Instant.now())
                .user(inviteeUser)
                .project(project)
                .build();
        projectMemberRepo.save(projectMember);


        return projectMemberMapper.getMemberResponse(projectMember);
    }



    @Override
    public MemberResponse changeTheRoleOfMemberByID(Long projectId, Long userId, Long memberId, InviteMemberRequest inviteMemberRequest) {
        if(ProjectMemberRole.OWNER.equals(inviteMemberRequest.role())){
            throw new RuntimeException("Member can't have Owner Role");
        }

        Project project = getProject(projectId);

        if(project==null || project.getDeletedAt()!=null) {
            throw new ResourceNotException("project", projectId.toString());
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(memberId,projectId);

        ProjectMember projectMember = projectMemberRepo.findById(projectMemberId).orElseThrow();
        projectMember.setRole(inviteMemberRequest.role());

        projectMemberRepo.save(projectMember);
        return projectMemberMapper.getMemberResponse(projectMember);

    }

    @Override
    public MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId) {
        return null;
    }
    private Project getProject(Long projectId) {
        return projectRepo.findById(projectId).orElseThrow(()-> new ResourceNotException("Project",projectId.toString()));
    }
}
