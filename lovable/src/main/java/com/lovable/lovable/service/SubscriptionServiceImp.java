package com.lovable.lovable.service;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.Repository.PlanRepo;
import com.lovable.lovable.Repository.SubscriptionRepo;
import com.lovable.lovable.Repository.UserRepo;
import com.lovable.lovable.dto.Subscription.SubscriptionResponse;
import com.lovable.lovable.entity.Plan;
import com.lovable.lovable.entity.Subscription;
import com.lovable.lovable.entity.SubsriptionStatus;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.exceptionHandler.ResourceNotException;
import com.lovable.lovable.mapper.SubscriptionMapper;
import com.stripe.exception.StripeException;
import com.stripe.model.billingportal.Session;
import com.stripe.param.billingportal.SessionCreateParams;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;

@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@Service
@Transactional
public class SubscriptionServiceImp implements SubscriptionService{
    PlanRepo planRepo;
    SubscriptionRepo subscriptionRepo;
    UserRepo userRepo;
    SubscriptionMapper subscriptionMapper;

    @Override
    public SubscriptionResponse createNewSubscription(String portalSubscriptionId,
                                                      SubsriptionStatus status, Instant currentPeriodStart,
                                                      Instant currentPeriodEnd, String portalCustomerId,String planId,
                                                      String userId) {
        User user = userRepo.findById(Long.valueOf(userId)).orElseThrow(()->new ResourceNotException("user",userId));
        Plan plan = planRepo.findById(Long.valueOf(planId)).orElseThrow(()->new ResourceNotException("plan",planId));

        Subscription subscription = Subscription.builder()

                .plan(plan)
                .user(user)
                .currentPeriodStart(currentPeriodStart)
                .currentPeriodEnd(currentPeriodEnd)
                .portalSubscriptionId(portalSubscriptionId)
                .status(status)
                .build();

        subscriptionRepo.save(subscription);

        user.setPaymentPortalId(portalCustomerId);

        userRepo.save(user);

        return subscriptionMapper.toSubscriptionResponse(subscription);
    }

    @Override
    public SubscriptionResponse updateSubscription(String portalSubscriptionId, Instant currentPeriodStart,
                                                   Instant currentPeriodEnd, String planId, String userId) {

        Subscription subscription = getSubscription(portalSubscriptionId);
        Long plan_Id = Long.parseLong(planId);

        User user = userRepo.findById(Long.valueOf(userId)).orElseThrow(()->new ResourceNotException("user",userId));
        if(!Objects.equals(user.getId(), subscription.getUser().getId())) throw  new RuntimeException("Requester User id not matched");
        if(!Objects.equals(subscription.getPlan().getId(), plan_Id)) {
            System.out.println("subscription plan changes");
            Plan plan = planRepo.findById(plan_Id).orElseThrow(()-> new ResourceNotException("plan",plan_Id.toString()));
            subscription.setPlan(plan);
        }

        if(subscription.getCurrentPeriodStart()!=currentPeriodStart){
            System.out.println("subscription start period updated");
            subscription.setCurrentPeriodStart(currentPeriodStart);
        }

        if(subscription.getCurrentPeriodEnd()!= currentPeriodEnd)
        {
            System.out.println("subscription end period updated");
            subscription.setCurrentPeriodEnd(currentPeriodEnd);
        }
        subscriptionRepo.save(subscription);

        return subscriptionMapper.toSubscriptionResponse(subscription);
    }

    private Subscription getSubscription(String portalSubscriptionId) {
        return subscriptionRepo.findByPortalSubscriptionId(portalSubscriptionId).orElseThrow(() -> new ResourceNotException(
                "Subscription", portalSubscriptionId));
    }

    @Override
    public SubscriptionResponse cancelSubscription(String portalSubscriptionId, Instant currentPeriodStart, Instant currentPeriodEnd) {
        Subscription subscription = getSubscription(portalSubscriptionId);
        subscription.setCurrentPeriodEnd(currentPeriodEnd);
        subscription.setStatus(SubsriptionStatus.CANCELED);
        subscriptionRepo.save(subscription);

        return subscriptionMapper.toSubscriptionResponse(subscription);
    }





}
