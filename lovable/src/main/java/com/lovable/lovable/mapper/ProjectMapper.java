package com.lovable.lovable.mapper;


import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectSummaryResponseWithUserInfo projectToProjectResponse(Project project);

    List<ProjectSummaryResponse> mapListOfProjectToSummaryResponse (List<Project> project);

    ProjectSummaryResponseWithUserInfo mapProjectToSummaryResponseWithUserInfo (Project project);
}
