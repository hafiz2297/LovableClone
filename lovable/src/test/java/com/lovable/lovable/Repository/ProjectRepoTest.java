package com.lovable.lovable.Repository;

import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.entity.Project;
import com.lovable.lovable.entity.ProjectMember;
import com.lovable.lovable.entity.ProjectMemberId;
import com.lovable.lovable.entity.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
 class ProjectRepoTest {
    @Autowired
    private ProjectRepo projectRepo;
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProjectMemberRepo projectMemberRepo;

   @BeforeAll
   static void setTimezone() {
      TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
   }
    @Test
    void shouldFindProjectForOwner() {

        // Arrange
        User user = User.builder()
                .email("sample_test@gmail.com")
                .name("sample_user")
                .passwordHash("")
                .paymentPortalId("2133")
                .build();

        Project project = Project.builder()
                .isPublic(true)
                .name("testing_project")
                .build();

        userRepo.save(user);
        projectRepo.save(project);

        projectMemberRepo.save(
                ProjectMember.builder()
                        .user(user)
                        .project(project)
                        .id(ProjectMemberId.builder()
                                .projectId(project.getId())
                                .userId(user.getId())
                                .build())
                        .role(ProjectMemberRole.OWNER)
                        .build()
        );

        // Act
        Optional<Project> result =
                projectRepo.getProjectById(
                        user.getId(),
                        project.getId(),
                        ProjectMemberRole.OWNER
                );

        // Assert
        assertTrue(result.isPresent());
        assertEquals(project.getId(), result.get().getId());
        assertEquals("testing_project", result.get().getName());
    }
    @Test
    void shouldReturnNoProjectFound() {

        // Arrange
        User user = User.builder()
                .email("sample_test@gmail.com")
                .name("sample_user")
                .passwordHash("")
                .paymentPortalId("2133")
                .build();

        Project project = Project.builder()
                .isPublic(true)
                .name("testing_project")
                .build();

        userRepo.save(user);
        projectRepo.save(project);


        // Act
        Optional<Project> result =
                projectRepo.getProjectById(
                        user.getId(),
                        project.getId(),
                        ProjectMemberRole.OWNER
                );

        // Assert
        assertFalse(result.isPresent());

    }
}

