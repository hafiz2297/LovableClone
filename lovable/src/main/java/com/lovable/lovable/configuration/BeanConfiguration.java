package com.lovable.lovable.configuration;

import com.stripe.StripeClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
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

    @Bean
    public ChatClient createChatClient(ChatClient.Builder chatClientBuilder){
      return   chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();

    }
}
