package com.lovable.lovable.service;

import com.lovable.lovable.dto.Subscription.SubscriptionResponse;
import com.lovable.lovable.entity.SubsriptionStatus;

import java.time.Instant;

public interface SubscriptionService {
    SubscriptionResponse createNewSubscription(String portalSubscriptionId, SubsriptionStatus status, Instant currentPeriodStart,
    Instant currentPeriodEnd,String portalCustomerId,String planId,String userId);


    SubscriptionResponse updateSubscription (String portalSubscriptionId,Instant currentPeriodStart,
                                             Instant currentPeriodEnd,String planId,String userId);

    SubscriptionResponse cancelSubscription (String portalSubscriptionId,Instant currentPeriodStart,
                                             Instant currentPeriodEnd);


}
