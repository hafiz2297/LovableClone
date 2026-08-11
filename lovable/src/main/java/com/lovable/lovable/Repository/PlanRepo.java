package com.lovable.lovable.Repository;

import com.lovable.lovable.entity.Plan;
import com.lovable.lovable.entity.PlanType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface PlanRepo extends JpaRepository<Plan, Long> {
    Optional<Plan> findByName(PlanType name);
}
