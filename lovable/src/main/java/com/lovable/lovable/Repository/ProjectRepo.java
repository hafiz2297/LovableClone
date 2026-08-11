package com.lovable.lovable.Repository;

import com.lovable.lovable.entity.AuthorityEnum.ProjectMemberRole;
import com.lovable.lovable.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;


@Repository
public interface ProjectRepo extends JpaRepository<Project,Long> {
    @Query("""
    SELECT p from Project p
    WHERE p.deletedAt IS NULL
    AND EXISTS(
    SELECT 1 From ProjectMember pm
    WHERE p.id=pm.id.projectId
    AND pm.id.userId = :userId
    )
    """)
    List<Project> getAllProjectGivenUserId(@Param("userId") Long userId);

    @Query(
            """
                    SELECT p From Project p
                    JOIN ProjectMember pm
                    ON pm.id.projectId = p.id
                    WHERE pm.id.userId = :userId
                    AND pm.id.projectId = :projectId
                    AND pm.role= :role
                    """

    )
    Optional<Project> getProjectById (@Param("userId") Long userId, @Param("projectId")Long projectId, @Param("role")ProjectMemberRole role);

}
