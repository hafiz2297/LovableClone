package com.lovable.lovable.mapper;

import com.lovable.lovable.dto.Subscription.SubscriptionResponse;
import com.lovable.lovable.entity.Subscription;
import com.lovable.lovable.entity.SubsriptionStatus;
import java.time.Instant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-12T11:01:16+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21 (Oracle Corporation)"
)
@Component
public class SubscriptionMapperImpl implements SubscriptionMapper {

    @Override
    public SubscriptionResponse toSubscriptionResponse(Subscription subscription) {
        if ( subscription == null ) {
            return null;
        }

        SubsriptionStatus status = null;
        Instant currentPeriodStart = null;
        Instant currentPeriodEnd = null;

        status = subscription.getStatus();
        currentPeriodStart = subscription.getCurrentPeriodStart();
        currentPeriodEnd = subscription.getCurrentPeriodEnd();

        SubscriptionResponse subscriptionResponse = new SubscriptionResponse( status, currentPeriodStart, currentPeriodEnd );

        return subscriptionResponse;
    }
}
