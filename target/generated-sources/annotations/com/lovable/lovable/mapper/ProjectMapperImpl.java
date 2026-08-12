package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Auth.UserProfile;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.Project;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T11:01:16+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21 (Oracle Corporation)"
)
@Component
public class ProjectMapperImpl implements ProjectMapper {

    @Override
    public ProjectSummaryResponseWithUserInfo projectToProjectResponse(Project project) {
        if ( project == null ) {
            return null;
        }

        String name = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        name = project.getName();
        createdAt = project.getCreatedAt();
        updatedAt = project.getUpdatedAt();

        UserProfile userProfile = null;

        ProjectSummaryResponseWithUserInfo projectSummaryResponseWithUserInfo = new ProjectSummaryResponseWithUserInfo( name, createdAt, updatedAt, userProfile );

        return projectSummaryResponseWithUserInfo;
    }

    @Override
    public List<ProjectSummaryResponse> mapListOfProjectToSummaryResponse(List<Project> project) {
        if ( project == null ) {
            return null;
        }

        List<ProjectSummaryResponse> list = new ArrayList<ProjectSummaryResponse>( project.size() );
        for ( Project project1 : project ) {
            list.add( projectToProjectSummaryResponse( project1 ) );
        }

        return list;
    }

    @Override
    public ProjectSummaryResponseWithUserInfo mapProjectToSummaryResponseWithUserInfo(Project project) {
        if ( project == null ) {
            return null;
        }

        String name = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        name = project.getName();
        createdAt = project.getCreatedAt();
        updatedAt = project.getUpdatedAt();

        UserProfile userProfile = null;

        ProjectSummaryResponseWithUserInfo projectSummaryResponseWithUserInfo = new ProjectSummaryResponseWithUserInfo( name, createdAt, updatedAt, userProfile );

        return projectSummaryResponseWithUserInfo;
    }

    protected ProjectSummaryResponse projectToProjectSummaryResponse(Project project) {
        if ( project == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        id = project.getId();
        name = project.getName();
        createdAt = project.getCreatedAt();
        updatedAt = project.getUpdatedAt();

        ProjectSummaryResponse projectSummaryResponse = new ProjectSummaryResponse( id, name, createdAt, updatedAt );

        return projectSummaryResponse;
    }
}
