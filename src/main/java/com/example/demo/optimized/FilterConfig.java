//package com.example.demo.optimized;
//
//import com.example.demo.filter.DomainAccessFilter;
//import org.springframework.boot.web.servlet.FilterRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
///**
// * Configuration to prevent DomainAccessFilter from being registered twice.
// *
// * Since DomainAccessFilter is marked with @Component and implements Filter,
// * Spring Boot would automatically register it with the servlet container.
// * We want this automatic registration to happen, but we need to ensure
// * it's NOT also added to the Spring Security filter chain.
// *
// * This configuration is actually not needed if you DON'T add DomainAccessFilter
// * to the Security filter chain (which is the recommended approach).
// *
// * This class is here for documentation purposes and can be removed if you're
// * confident DomainAccessFilter is only registered via @Component.
// */
//@Configuration
//public class FilterConfig {
//
//    /**
//     * Explicitly configure DomainAccessFilter registration.
//     * This gives us full control over its registration parameters.
//     */
//    @Bean
//    public FilterRegistrationBean<DomainAccessFilter> domainAccessFilterRegistration(
//            DomainAccessFilter filter) {
//
//        FilterRegistrationBean<DomainAccessFilter> registration =
//            new FilterRegistrationBean<>(filter);
//
//        // Apply to all URLs
//        registration.addUrlPatterns("/*");
//
//        // Ensure it runs first (before Spring Security's DelegatingFilterProxy)
//        registration.setOrder(1);
//
//        // Give it a name for identification in logs
//        registration.setName("domainAccessFilter");
//
//        return registration;
//    }
//}