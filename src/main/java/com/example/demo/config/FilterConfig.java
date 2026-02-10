package com.example.demo.config;

import com.example.demo.filter.DomainAccessFilter;
import com.example.demo.service.DomainAccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
@RequiredArgsConstructor
public class FilterConfig {

    private final DomainAccessService domainAccessService;

    @Bean
    public FilterRegistrationBean<DomainAccessFilter> domainAccessFilter() {
        // Create filter instance
        DomainAccessFilter filter = new DomainAccessFilter(domainAccessService);

        FilterRegistrationBean<DomainAccessFilter> registration =
            new FilterRegistrationBean<>(filter);

        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE); // Run FIRST
        registration.setName("domainAccessFilter");

        return registration;
    }
}