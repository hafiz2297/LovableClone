package com.lovable.lovable.service;

import com.lovable.lovable.entity.PlanType;

public interface PlanService {
    String getCheckOutUrl (PlanType planType);
    String getPortalCustomerId(Long userId);



}
