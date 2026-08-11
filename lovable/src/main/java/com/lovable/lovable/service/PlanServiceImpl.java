package com.lovable.lovable.service;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.Repository.PlanRepo;
import com.lovable.lovable.Repository.UserRepo;
import com.lovable.lovable.entity.Plan;
import com.lovable.lovable.entity.PlanType;
import com.lovable.lovable.entity.User;
import com.lovable.lovable.exceptionHandler.ResourceNotException;
import com.stripe.StripeClient;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
public class PlanServiceImpl implements PlanService{

    PlanRepo planRepo;
    StripeClient stripeClient;
    UserRepo userRepo;


    @Override
    public String getCheckOutUrl(PlanType planType) {
        Optional<Plan> plan = planRepo.findByName(planType);
        User user = AuthUtils.getUserFromSecurityUserContext();
        if(!plan.isPresent()){
            throw new ResourceNotException("Plan", planType.name());
        }

        SessionCreateParams params =
                SessionCreateParams.builder()
                        .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                        .setSuccessUrl("http://localhost:8080/success.html")
                        .setCancelUrl("http://localhost:8080/cancel.html")
                        .setSubscriptionData(SessionCreateParams.SubscriptionData.builder()
                                .setBillingMode(SessionCreateParams.SubscriptionData.BillingMode.builder()
                                        .setType(SessionCreateParams.SubscriptionData.BillingMode.Type.FLEXIBLE)
                                        .build())
                                // Add metadata here for the subscription
                                .putAllMetadata(Map.of(
                                        "planId", String.valueOf(plan.get().getId()),
                                        "userId", String.valueOf(user.getId())
                                ))
                                .build())
                        .addLineItem(
                                SessionCreateParams.LineItem.builder()
                                        .setQuantity(1L)
                                        .setPrice(plan.map(Plan::getPlanPriceId).orElse(""))
                                        .build())
                        .setCustomer(user.getPaymentPortalId() == null ? null : user.getPaymentPortalId())
                        .build();

        Session session;
        try {
            session = stripeClient.v1().checkout().sessions().create(params);
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }

        return session.getUrl();
    }
    public String getPortalCustomerId(Long userId){
        User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotException("user",userId.toString()));
        com.stripe.param.billingportal.SessionCreateParams params = com.stripe.param.billingportal.SessionCreateParams.builder()
                .setCustomer(user.getPaymentPortalId())  // Your customer ID
                .setReturnUrl("https://yourdomain.com/account")
                // Where to redirect after
                .build();
        com.stripe.model.billingportal.Session session;
        try {
            session= stripeClient.v1().billingPortal().sessions().create(params);
        }catch (Exception e){
            throw new RuntimeException("unable to create portal url");
        }
        return session.getUrl();
    }
}
