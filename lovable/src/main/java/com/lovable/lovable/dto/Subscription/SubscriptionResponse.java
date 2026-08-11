package com.lovable.lovable.dto.Subscription;

import com.lovable.lovable.entity.SubsriptionStatus;

import java.time.Instant;

public record SubscriptionResponse(SubsriptionStatus status, Instant currentPeriodStart,Instant currentPeriodEnd) {

}
