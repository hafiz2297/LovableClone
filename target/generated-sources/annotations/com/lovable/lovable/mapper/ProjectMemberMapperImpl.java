package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Member.MemberResponse;
import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.entity.ProjectMember;
import com.lovable.lovable.entity.User;
import java.time.Instant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-09-13T17:48:39+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21 (Oracle Corporation)"
)
@Component
public class ProjectMemberMapperImpl implements ProjectMemberMapper {

    @Override
    public MemberResponse getMemberResponse(ProjectMember projectMember) {
        if ( projectMember == null ) {
            return null;
        }

        String name = null;
        Long userId = null;
        String email = null;
        ProjectMemberRole role = null;
        Instant invitedAt = null;

        name = projectMemberUserName( projectMember );
        userId = projectMemberUserId( projectMember );
        email = projectMemberUserEmail( projectMember );
        role = projectMember.getRole();
        invitedAt = projectMember.getInvitedAt();

        String avatarUrl = null;

        MemberResponse memberResponse = new MemberResponse( userId, email, name, avatarUrl, role, invitedAt );

        return memberResponse;
    }

    private String projectMemberUserName(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getName();
    }

    private Long projectMemberUserId(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String projectMemberUserEmail(ProjectMember projectMember) {
        User user = projectMember.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getEmail();
    }
}
