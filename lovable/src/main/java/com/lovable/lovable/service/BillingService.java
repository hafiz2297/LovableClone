package com.lovable.lovable.service;

import com.lovable.lovable.dto.Subscription.SubscriptionResponse;

public interface BillingService {
    void handleWebHooksPaymentService (String eventType, Object payload);
}
