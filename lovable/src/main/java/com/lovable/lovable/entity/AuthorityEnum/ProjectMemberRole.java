package com.lovable.lovable.entity.AuthorityEnum;

import lombok.Getter;

import java.util.Set;
@Getter
public enum ProjectMemberRole {
    EDITOR(Set.of(Permission.EDIT_PROJECT,
            Permission.VIEW_PROJECT)),
    VIEWER(Set.of(Permission.VIEW_PROJECT)),
    OWNER(
            Set.of(Permission.ADD_ROLE,
            Permission.MANAGE_PROJECT_MEMBER,
            Permission.DELETE_PROJECT,
            Permission.EDIT_PROJECT,
            Permission.VIEW_PROJECT)

    );

    private final Set<Permission> permission;
    ProjectMemberRole(Set<Permission> permission) {
        this.permission = permission;
    }


}
