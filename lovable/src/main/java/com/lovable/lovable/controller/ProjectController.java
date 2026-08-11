package com.lovable.lovable.controller;

import com.lovable.lovable.configuration.Security;
import com.lovable.lovable.dto.Project.ProjectRequest;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.dto.Project.ProjectSummaryResponseWithUserInfo;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.lovable.lovable.AuthUtils.getUserFromSecurityUserContext;

@RestController
@RequestMapping("api/v1/project/")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping()
    public ResponseEntity<List<ProjectSummaryResponse>> getUserProjectResponse (){

        return ResponseEntity.ok(projectService.getUserProjectSummary(getUserFromSecurityUserContext()));
    }



    @GetMapping("{id}")
    public ResponseEntity<ProjectSummaryResponseWithUserInfo> getProjectById(@PathVariable Long id){

        return  ResponseEntity.ok(projectService.getProjectById(id, getUserFromSecurityUserContext()));
    }

    @PostMapping()
    public ResponseEntity<ProjectSummaryResponseWithUserInfo> creaateProject(@RequestBody @Valid ProjectRequest projectRequest){

        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createdNewProject(getUserFromSecurityUserContext(),projectRequest));
    }

    @PatchMapping("{id}")
    public ResponseEntity<ProjectSummaryResponseWithUserInfo> updateProject (@PathVariable Long id,
                                                                 @RequestBody @Valid ProjectRequest projectRequest){

        return ResponseEntity.ok(projectService.updateProject(getUserFromSecurityUserContext(),id,projectRequest));
    }

}
