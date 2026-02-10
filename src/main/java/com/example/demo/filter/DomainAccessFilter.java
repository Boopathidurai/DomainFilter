package com.example.demo.filter;

import com.example.demo.service.DomainAccessService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public record DomainAccessFilter(DomainAccessService accessService) implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String host = req.getServerName();
        String uri = req.getRequestURI();

        if (!accessService.isAccessAllowed(host, uri)) {
            res.setStatus(HttpServletResponse.SC_FORBIDDEN);
            res.getWriter().write("Access denied for external domain");
            return;
        }

        chain.doFilter(request, response);
    }
}
