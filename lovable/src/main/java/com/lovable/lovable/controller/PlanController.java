package com.lovable.lovable.controller;

import com.lovable.lovable.AuthUtils;
import com.lovable.lovable.Repository.PlanRepo;
import com.lovable.lovable.dto.Plan.PlanCheckoutUrlRequest;
import com.lovable.lovable.service.PlanService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.RequestResponseBodyMethodProcessor;

@RequiredArgsConstructor
@RequestMapping("api/v1/plan")
@RestController
public class PlanController {
    private final PlanService planService;


    @GetMapping()
    public ResponseEntity<String> getPlanCheckOutUrl(@RequestBody PlanCheckoutUrlRequest planCheckoutUrlRequest){
        return ResponseEntity.ok(planService.getCheckOutUrl(planCheckoutUrlRequest.planType()));
    }

    @GetMapping("/customer/portal")
    public ResponseEntity<String> getCustomerPortal(){
    return ResponseEntity.ok(planService.getPortalCustomerId(AuthUtils.getUserFromSecurityUserContext().getId()));
    }

}
