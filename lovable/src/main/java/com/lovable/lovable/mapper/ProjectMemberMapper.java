package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Member.MemberResponse;
import com.lovable.lovable.entity.ProjectMember;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {
    @Mapping(source = "user.name",target = "name")
    @Mapping(source = "user.id",target = "userId")
    @Mapping(source = "user.email",target = "email")
    MemberResponse getMemberResponse (ProjectMember projectMember);
}
