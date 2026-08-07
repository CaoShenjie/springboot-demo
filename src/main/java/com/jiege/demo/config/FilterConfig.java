package com.jiege.demo.config;

import com.jiege.demo.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class FilterConfig {
    private final JwtAuthenticationFilter jwtFilter;



    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter>
    jwtFilterRegistration(){


        FilterRegistrationBean<JwtAuthenticationFilter>
                bean =
                new FilterRegistrationBean<>();


        bean.setFilter(jwtFilter);


        bean.addUrlPatterns(
                "/*"
        );


        bean.setOrder(1);


        return bean;

    }

}
