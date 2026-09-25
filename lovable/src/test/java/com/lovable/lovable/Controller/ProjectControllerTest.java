package com.lovable.lovable.Controller;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.controller.AuthController;
import com.lovable.lovable.controller.ProjectController;
import com.lovable.lovable.dto.Project.ProjectSummaryResponse;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.service.AuthService;
import com.lovable.lovable.service.ProjectService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import javax.net.ssl.SSLEngineResult;
import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)

 class ProjectControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    AuthUtils authUtils;;

    @MockitoBean
    ProjectService projectService;

    @Test
    void shouldReturnListOfProjectWithApiResponseCode200() throws Exception {


        when(projectService.getUserProjectSummary(any(User.class))).thenReturn(List.of(new ProjectSummaryResponse(1L,"testing", Instant.now(),Instant.now())));

        mockMvc.perform(get("/api/v1/project/"))
                .andExpect(status().isOk());
    }
    @BeforeAll
       static void getUserDetails() {
        UserDetails user = User.builder()
                .email("sample_test@gmail.com")
                .name("sample_user")
                .passwordHash("")
                .paymentPortalId("2133")
                .build();
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        user,
                        null,
                        List.of()
                );
        SecurityContextHolder.getContext()
                .setAuthentication(authentication);
    }
}
