package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Subscription.SubscriptionResponse;
import com.lovable.lovable.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {
    SubscriptionResponse toSubscriptionResponse (Subscription subscription);
}
