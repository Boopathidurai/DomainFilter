//package com.example.demo.optimized;
//
//import com.example.demo.config.DomainAccessProperties;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//
///**
// * Service for evaluating domain-based access control rules.
// *
// * Logic:
// * - Internal domains (not in filterDomains list): Full access to all paths
// * - External domains (in filterDomains list): Only allowed to access whitelisted paths
// */
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class DomainAccessService {
//
//    private final DomainAccessProperties properties;
//
//    // Use Sets for O(1) lookup performance instead of O(n) list contains()
//    private Set<String> filterDomainsSet;
//    private List<String> filterPaths;
//
//    @PostConstruct
//    public void init() {
//        // Convert list to set for faster lookups (O(1) vs O(n))
//        filterDomainsSet = new HashSet<>();
//
//        // Normalize domains to lowercase during initialization
//        for (String domain : properties.getFilterDomains()) {
//            if (domain != null && !domain.isEmpty()) {
//                filterDomainsSet.add(domain.toLowerCase().trim());
//            }
//        }
//
//        filterPaths = properties.getFilterPaths();
//
//        // Log configuration on startup for debugging
//        log.info("DomainAccessService initialized");
//        log.info("Restricted domains (external): {}", filterDomainsSet);
//        log.info("Whitelisted paths for external domains: {}", filterPaths);
//
//        // Validate configuration
//        if (filterDomainsSet.isEmpty()) {
//            log.warn("No domains configured in filter-domains. All domains will be treated as internal (full access).");
//        }
//        if (!filterDomainsSet.isEmpty() && filterPaths.isEmpty()) {
//            log.warn("External domains configured but no whitelisted paths. All external domain requests will be blocked.");
//        }
//    }
//
//    /**
//     * Determines if access should be allowed for the given host and path.
//     *
//     * @param host The hostname from the request (already normalized to lowercase)
//     * @param path The URI path from the request
//     * @return true if access is allowed, false if access should be denied
//     */
//    public boolean isAccessAllowed(String host, String path) {
//        if (host == null || path == null) {
//            log.warn("Null host or path received - denying access");
//            return false;
//        }
//
//        // Normalize host to lowercase for comparison
//        String normalizedHost = host.toLowerCase();
//
//        // Check if host is in the restricted (external) domains list
//        boolean isExternalDomain = filterDomainsSet.contains(normalizedHost);
//
//        if (!isExternalDomain) {
//            // Internal/trusted domain -> allow all paths
//            log.trace("Host '{}' is internal domain - full access granted", normalizedHost);
//            return true;
//        }
//
//        // External domain -> check if path is whitelisted
//        boolean pathAllowed = filterPaths.stream()
//                .anyMatch(allowedPath -> path.startsWith(allowedPath));
//
//        if (pathAllowed) {
//            log.debug("External host '{}' accessing whitelisted path '{}'", normalizedHost, path);
//        } else {
//            log.debug("External host '{}' blocked from accessing path '{}'", normalizedHost, path);
//        }
//
//        return pathAllowed;
//    }
//
//    /**
//     * For testing/debugging - check if a domain is considered external
//     */
//    public boolean isExternalDomain(String host) {
//        return filterDomainsSet.contains(host.toLowerCase());
//    }
//
//    /**
//     * Get current configuration (for admin endpoints or debugging)
//     */
//    public Set<String> getFilteredDomains() {
//        return new HashSet<>(filterDomainsSet); // Return copy to prevent modification
//    }
//
//    public List<String> getAllowedPaths() {
//        return List.copyOf(filterPaths); // Return immutable copy
//    }
//}