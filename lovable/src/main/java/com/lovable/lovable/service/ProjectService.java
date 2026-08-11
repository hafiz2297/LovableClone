package com.lovable.lovable.service;

import com.lovable.lovable.dto.Project.ProjectRequest;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.User;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjectSummary(User user);

    ProjectSummaryResponseWithUserInfo getProjectById(Long projectId, User user);

    ProjectSummaryResponseWithUserInfo createdNewProject(User user, ProjectRequest projectRequest);

    ProjectSummaryResponseWithUserInfo updateProject(User user, Long id, ProjectRequest projectRequest);

}
