package com.lovable.lovable.configuration;

import com.stripe.StripeClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public StripeClient stripeClient(
            @Value("${payments.stripe.secretKey}") String secretKey) {
        return new StripeClient(secretKey);
    }
}
