//package com.example.demo.optimized;
//
//import jakarta.validation.constraints.NotNull;
//import lombok.Getter;
//import lombok.Setter;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.validation.annotation.Validated;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * Configuration properties for domain-based access control.
// *
// * Example configuration:
// *
// * app:
// *   domain-access:
// *     filter-domains:
// *       - external.com
// *       - partner.org
// *     filter-paths:
// *       - /api/public
// *       - /health
// *       - /actuator/health
// */
//@ConfigurationProperties(prefix = "app.domain-access")
//@Validated
//@Getter
//@Setter
//public class DomainAccessProperties {
//
//    /**
//     * List of external/restricted domains.
//     * Domains in this list will only have access to paths specified in filterPaths.
//     * Domains NOT in this list are considered internal and have full access.
//     */
//    @NotNull
//    private List<String> filterDomains = new ArrayList<>();
//
//    /**
//     * List of path prefixes that external domains are allowed to access.
//     * Uses startsWith matching (e.g., "/api/public" matches "/api/public/users").
//     */
//    @NotNull
//    private List<String> filterPaths = new ArrayList<>();
//}