package com.lovable.lovable.PreAuthorize;

import com.lovable.lovable.Repository.ProjectMemberRepo;
import com.lovable.lovable.entity.AuthorityEnum.Permission;
import com.lovable.lovable.entity.ProjectMember;
import com.lovable.lovable.entity.ProjectMemberId;
import com.lovable.lovable.entity.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

import static com.lovable.lovable.AuthUtils.getUserFromSecurityUserContext;

@Component("ProjectMemberPreAuthorize")
@Getter
@Setter
@RequiredArgsConstructor

public class ProjectMemberPreAuthorize {
    private final ProjectMemberRepo projectMemberRepo;
    public boolean checkUserHasManageProjectMemberRole (Long projectId){
        User user = getUserFromSecurityUserContext();
        Optional<ProjectMember> projectMember = projectMemberRepo.findById(new ProjectMemberId(user.getId(),projectId));
        if(projectMember.isEmpty()) return false;
        Set<Permission> permissionSet = projectMember.get().getRole().getPermission();
        return permissionSet.contains(Permission.MANAGE_PROJECT_MEMBER);
    }
}
