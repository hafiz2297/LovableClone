package com.lovable.lovable.service;



import com.lovable.lovable.entity.SubsriptionStatus;
import com.stripe.model.Subscription;
import com.stripe.model.SubscriptionItem;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class StripeBillingService implements BillingService{
        private final SubscriptionService subscriptionService;


    @Override
    public void handleWebHooksPaymentService(String eventType, Object payload) {
        // Handle the subscription events
        switch (eventType) {
            case "customer.subscription.created":
                Subscription createdSubscription = (Subscription) payload;
                handleSubscriptionCreated(createdSubscription);
                break;

            case "customer.subscription.updated":
                Subscription updatedSubscription = (Subscription) payload;
                handleSubscriptionUpdated(updatedSubscription);
                break;

            case "customer.subscription.deleted":
                Subscription deletedSubscription = (Subscription) payload;
                handleSubscriptionCancelled(deletedSubscription);
                break;

            case "customer.subscription.trial_will_end":
                Subscription trialEndingSubscription = (Subscription) payload;
                handleSubscriptionTrialWillEnd(trialEndingSubscription);
                break;

            default:
                System.out.println("Unhandled event type: " + eventType);
        }

    }

    private void handleSubscriptionCreated(Subscription subscription) {
        System.out.println("Subscription created: " + subscription.getId());
        System.out.println("Customer: " + subscription.getCustomer());
        System.out.println("Status: " + subscription.getStatus());
        SubscriptionItem item = subscription.getItems().getData().get(0);


        Instant startDate =Instant.ofEpochSecond(item.getCurrentPeriodStart());
        Instant endDate =Instant.ofEpochSecond(item.getCurrentPeriodEnd());
        System.out.println("Current period start: " + startDate );
        System.out.println("Current period end: " + endDate);
        Map<String, String>metaData = subscription.getMetadata();
        subscriptionService.createNewSubscription(subscription.getId(), SubsriptionStatus.ACTIVE,startDate,endDate,
                subscription.getCustomer(),metaData.get("planId"),metaData.get("userId"));
    }

    private void handleSubscriptionUpdated(Subscription subscription) {
        System.out.println("Subscription updated: " + subscription.getId());
        System.out.println("Status: " + subscription.getStatus());
        SubscriptionItem item = subscription.getItems().getData().get(0);
        Instant startDate =Instant.ofEpochSecond(item.getCurrentPeriodStart());
        Instant endDate =Instant.ofEpochSecond(item.getCurrentPeriodEnd());
        System.out.println("Current period start: " + startDate );
        System.out.println("Current period end: " + endDate);
        Map<String, String>metaData = subscription.getMetadata();


        subscriptionService.updateSubscription(subscription.getId(),startDate,endDate,
                metaData.get("planId"),metaData.get("userId")) ;

    }

    private void handleSubscriptionCancelled(Subscription subscription) {

        String subscriptionId = subscription.getId();
        String customerId= subscription.getCustomer();
        SubscriptionItem item = subscription.getItems().getData().get(0);
        Instant startDate =Instant.ofEpochSecond(item.getCurrentPeriodStart());
        System.out.println("Subscription cancelled: " + subscriptionId);
        System.out.println("Customer Id: " + customerId);
        System.out.println("Cancelled at: " + subscription.getCanceledAt());
        System.out.println("Cancel at period end: " + subscription.getCancelAtPeriodEnd());

        subscriptionService.cancelSubscription(subscriptionId,startDate, Instant.ofEpochSecond(subscription.getCanceledAt()));

    }

    private void handleSubscriptionTrialWillEnd(Subscription subscription) {
        System.out.println("Subscription trial will end: " + subscription.getId());
        System.out.println("Trial end: " + subscription.getTrialEnd());
    }

    }

