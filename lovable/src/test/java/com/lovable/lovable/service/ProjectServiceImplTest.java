package com.lovable.lovable.service;

import com.lovable.lovable.Repository.ProjectMemberRepo;
import com.lovable.lovable.Repository.ProjectRepo;
import com.lovable.lovable.dto.Auth.UserProfile;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.entity.Project;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.exceptionHandler.ResourceNotException;
import com.lovable.lovable.mapper.ProjectMapper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class ProjectServiceImplTest {
    @Mock
    private ProjectRepo projectRepo;
    @Mock
    private ProjectMemberRepo projectMemberRepo;
    @Mock
    ProjectMapper projectMapper;
    @InjectMocks
    private ProjectServiceImpl projectService;
    static User user;
    @BeforeAll
    static void  constructTestUser (){
       user= User.builder()
                .Id(1L)
                .email("testing_email@gmail.com")
                .build();
    }

    @Test
    void shouldReturnProjectWithGivenProjectIdAndUser (){
        Optional<Project> project = Optional.ofNullable(Project.builder()
                        .name("testing project")
                        .isPublic(false)
                .build());

        when(projectRepo.getProjectById(user.getId(),1L, ProjectMemberRole.OWNER)).thenReturn(
                project);
        ProjectSummaryResponseWithUserInfo projectExpectedResponse = new ProjectSummaryResponseWithUserInfo("testing project",
                Instant.now(),Instant.now());

        when(projectMapper.mapProjectToSummaryResponseWithUserInfo(project.get())).thenReturn(projectExpectedResponse);
        ProjectSummaryResponseWithUserInfo projectActualResponse =projectService.getProjectById(1L,user);

        assertEquals(projectExpectedResponse,projectActualResponse);

        // Verify
        verify(projectRepo).getProjectById(
                1L,
                1L,
                ProjectMemberRole.OWNER
        );

        verify(projectMapper)
                .mapProjectToSummaryResponseWithUserInfo(project.get());
    }

    @Test
    void shouldThrowResourceNotExceptionWhenProjectDoesNotExist(){

        when(projectRepo.getProjectById(user.getId(),1L, ProjectMemberRole.OWNER)).thenReturn(Optional.empty());

        assertThrows(ResourceNotException.class,() -> {
            projectService.getProjectById(1L,user);
        });

    }

    @Test
    void returnListOfProjectWhenUserAndProjectExists(){
        List<Project> listOfProject= List.of(Project.builder().name("testing project")
                .isPublic(false).build());

        List<ProjectSummaryResponse> projectSummaryResponseList1=List.of(
                new ProjectSummaryResponse(1L,listOfProject.get(0).getName(),Instant.now(),Instant.now()));
        when(projectRepo.getAllProjectGivenUserId(user.getId())).thenReturn(listOfProject);
        when(projectMapper.mapListOfProjectToSummaryResponse(listOfProject)).thenReturn(projectSummaryResponseList1);
        List<ProjectSummaryResponse> projectSummaryResponseList= projectService.getUserProjectSummary(user);

        assertArrayEquals(projectSummaryResponseList.toArray(),projectSummaryResponseList1.toArray());
        assertEquals(projectSummaryResponseList.size(),projectSummaryResponseList1.size());
    }
}
