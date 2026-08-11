package com.lovable.lovable.Repository;

import com.lovable.lovable.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepo extends JpaRepository<Subscription,Long> {

    Optional<Subscription> findByPortalSubscriptionId(String portalSubscriptionId);
}
