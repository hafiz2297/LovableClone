package com.lovable.lovable.Repository;

import com.lovable.lovable.entity.ProjectMember;
import com.lovable.lovable.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectMemberRepo extends JpaRepository<ProjectMember, ProjectMemberId> {
    List<ProjectMember>  findByProjectId(Long projectId);
}
