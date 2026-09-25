package com.lovable.lovable.service;

import com.lovable.lovable.Repository.ProjectMemberRepo;
import com.lovable.lovable.Repository.ProjectRepo;
import com.lovable.lovable.Repository.UserRepo;
import com.lovable.lovable.dto.Project.ProjectRequest;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.*;
import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.exceptionHandler.ResourceNotException;
import com.lovable.lovable.mapper.ProjectMapper;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
@RequiredArgsConstructor
@Service
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@Transactional
public class ProjectServiceImpl implements ProjectService{
    ProjectRepo projectRepo;
    ProjectMemberRepo projectMemberRepo;
    ProjectMapper projectMapper;
    @Override
    public List<ProjectSummaryResponse> getUserProjectSummary(User user) {
        List<Project> projectList= projectRepo.getAllProjectGivenUserId(user.getId());
        return projectMapper.mapListOfProjectToSummaryResponse(projectList);
    }

    @Override
    public ProjectSummaryResponseWithUserInfo getProjectById(Long projectId, User user) {
        return projectMapper.mapProjectToSummaryResponseWithUserInfo(
                getProjectWithId(projectId, user.getId()));
    }

    @Override
    public ProjectSummaryResponseWithUserInfo createdNewProject(User user, ProjectRequest projectRequest) {

        Project project = Project.builder()
                .name(projectRequest.name())
                .build();
        projectRepo.save(project);

        ProjectMemberId projectMemberId =  new ProjectMemberId(user.getId(),project.getId());

        ProjectMember projectMember = ProjectMember.builder()
                .project(project)
                .id(projectMemberId)
                .role(ProjectMemberRole.OWNER)
                .user(user)
                .build();
        projectMemberRepo.save(projectMember);
        ProjectSummaryResponseWithUserInfo projectSummaryResponseWithUserInfo= projectMapper.projectToProjectResponse(project);
        return projectSummaryResponseWithUserInfo;
    }

    @Override
    public ProjectSummaryResponseWithUserInfo updateProject(User user, Long id, ProjectRequest projectRequest) {
        Project project = getProjectWithId(id, user.getId());
        project.setName(projectRequest.name());
        projectRepo.save(project);
        return projectMapper.mapProjectToSummaryResponseWithUserInfo(project);
    }
    private Project getProjectWithId(Long projectId, Long userId) {
        return projectRepo.getProjectById(
                userId, projectId,ProjectMemberRole.OWNER).orElseThrow(
                        ()-> new ResourceNotException("Project",projectId.toString()));
    }
}
