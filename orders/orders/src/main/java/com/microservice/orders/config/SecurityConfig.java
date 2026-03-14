package com.microservice.orders.config;

import com.microservice.orders.service.ApiFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Autowired
    private ApiFilter apiFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
    {
      httpSecurity.csrf(csrf->csrf.disable())
              .authorizeHttpRequests(
                      auth->
                              auth.requestMatchers("/order/traders/**")
                              .hasRole("TRADER")
                              .requestMatchers("/order/admin/**")
                              .hasRole("ADMIN")
                              .requestMatchers("/order/viewers/**")
                              .hasRole("VIEWER")
                              .anyRequest().permitAll()
              )
              .addFilterBefore(apiFilter, UsernamePasswordAuthenticationFilter.class);
      return httpSecurity.build();
    }

}
