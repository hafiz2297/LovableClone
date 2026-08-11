package com.lovable.lovable.entity;

import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
@FieldDefaults(level = AccessLevel.PRIVATE )
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "project_member")
public class ProjectMember {
    @EmbeddedId
    ProjectMemberId id;
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("projectId")
    Project project;
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    User user;
    @Enumerated(EnumType.STRING)
    ProjectMemberRole role;
    Instant  acceptedAt;
    Instant invitedAt;

}
