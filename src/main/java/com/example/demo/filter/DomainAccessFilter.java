package com.example.demo.filter;

import com.example.demo.service.DomainAccessService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
@RequiredArgsConstructor
public class DomainAccessFilter implements Filter {
    private final DomainAccessService accessService;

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
