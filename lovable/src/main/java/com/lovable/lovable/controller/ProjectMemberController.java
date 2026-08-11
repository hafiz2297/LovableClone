package com.lovable.lovable.controller;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.dto.Member.InviteMemberRequest;
import com.lovable.lovable.dto.Member.MemberResponse;
import com.lovable.lovable.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.data.querydsl.binding.SingleValueBinding;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.List;

@RestController
@RequestMapping("api/v1/project/{projectId}/member")
@RequiredArgsConstructor
public class ProjectMemberController {
        private final ProjectMemberService projectMemberService;

        @GetMapping
        public ResponseEntity<List<MemberResponse>> getAllMemberByProjectId (@PathVariable Long projectId){
            Long id = AuthUtils.getUserFromSecurityUserContext().getId();
            return ResponseEntity.ok(projectMemberService.getAllMemberByProjectId(projectId,id));
            }
        @PostMapping
        public ResponseEntity<MemberResponse> addMemberByProjectId (@PathVariable Long projectId,
                                                                    @RequestBody  InviteMemberRequest inviteMemberRequest){
            Long userId=AuthUtils.getUserFromSecurityUserContext().getId();
            return ResponseEntity.ok(projectMemberService.addMemberByProjectId(projectId,userId,inviteMemberRequest));
            }


        @PatchMapping("{memberId}")
        @PreAuthorize("@ProjectMemberPreAuthorize.checkUserHasManageProjectMemberRole(#projectId)")
        public ResponseEntity<MemberResponse> changeTheRoleOfMemberByID(@PathVariable Long projectId,
                                                                        @PathVariable Long memberId,
                                                                        @RequestBody  InviteMemberRequest inviteMemberRequest){
            Long userId = AuthUtils.getUserFromSecurityUserContext().getId();
            return ResponseEntity.ok(projectMemberService.changeTheRoleOfMemberByID(projectId,userId,memberId,inviteMemberRequest));
        }

        @DeleteMapping("/{memberId}")
        public ResponseEntity<MemberResponse> deleteProjectMember(
                @PathVariable Long projectId,
                @PathVariable Long memberId
        ) {
            Long userId = AuthUtils.getUserFromSecurityUserContext().getId();
            return ResponseEntity.ok(projectMemberService.deleteProjectMember(projectId, memberId, userId));
        }


}
