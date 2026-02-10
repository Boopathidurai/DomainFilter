//package com.example.demo.optimized;
//
//import com.example.demo.service.DomainAccessService;
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.core.Ordered;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
///**
// * Servlet filter for domain-based access control.
// * Executes BEFORE Spring Security to efficiently block unauthorized domains.
// *
// * This filter checks if incoming requests from external domains should be allowed
// * based on configured domain and path whitelist rules.
// */
//@Component
//@RequiredArgsConstructor
//@Slf4j
//@Order(Ordered.HIGHEST_PRECEDENCE) // Run before all other filters
//public class DomainAccessFilter implements Filter {
//
//    private final DomainAccessService accessService;
//
//    @Override
//    public void doFilter(ServletRequest request,
//                         ServletResponse response,
//                         FilterChain chain)
//            throws IOException, ServletException {
//
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
//
//        String host = extractHost(httpRequest);
//        String uri = httpRequest.getRequestURI();
//
//        // Log incoming request details at TRACE level for debugging
//        if (log.isTraceEnabled()) {
//            log.trace("Domain access check - Host: {}, URI: {}, Method: {}",
//                     host, uri, httpRequest.getMethod());
//        }
//
//        // Check if access should be allowed
//        if (!accessService.isAccessAllowed(host, uri)) {
//            log.warn("Access denied - Host: {}, URI: {}, Remote IP: {}",
//                    host, uri, httpRequest.getRemoteAddr());
//
//            handleAccessDenied(httpResponse, host, uri);
//            return; // Stop filter chain
//        }
//
//        // Access allowed, continue filter chain
//        log.debug("Access granted - Host: {}, URI: {}", host, uri);
//        chain.doFilter(request, response);
//    }
//
//    /**
//     * Extracts hostname from request, handling edge cases.
//     * Uses X-Forwarded-Host if behind proxy, falls back to Host header.
//     */
//    private String extractHost(HttpServletRequest request) {
//        // Check for proxy headers first (standard in production environments)
//        String forwardedHost = request.getHeader("X-Forwarded-Host");
//        if (forwardedHost != null && !forwardedHost.isEmpty()) {
//            // Take first host if multiple proxies
//            String host = forwardedHost.split(",")[0].trim();
//            return normalizeHost(host);
//        }
//
//        // Fallback to standard Host header
//        String serverName = request.getServerName();
//        return normalizeHost(serverName);
//    }
//
//    /**
//     * Normalizes hostname to lowercase and removes port if present.
//     */
//    private String normalizeHost(String host) {
//        if (host == null || host.isEmpty()) {
//            return "unknown";
//        }
//
//        // Remove port if present (e.g., "example.com:8080" -> "example.com")
//        int colonIndex = host.indexOf(':');
//        if (colonIndex > 0) {
//            host = host.substring(0, colonIndex);
//        }
//
//        return host.toLowerCase().trim();
//    }
//
//    /**
//     * Sends 403 Forbidden response with proper headers and body.
//     */
//    private void handleAccessDenied(HttpServletResponse response,
//                                    String host,
//                                    String uri) throws IOException {
//        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//        response.setContentType("application/json");
//        response.setCharacterEncoding("UTF-8");
//
//        // Return JSON response for better API integration
//        String jsonResponse = String.format(
//            "{\"error\":\"Access Forbidden\",\"message\":\"Access denied for domain '%s' to path '%s'\",\"status\":403}",
//            host, uri
//        );
//
//        response.getWriter().write(jsonResponse);
//        response.getWriter().flush();
//    }
//
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
//        log.info("DomainAccessFilter initialized - Running at HIGHEST_PRECEDENCE");
//    }
//
//    @Override
//    public void destroy() {
//        log.info("DomainAccessFilter destroyed");
//    }
//}