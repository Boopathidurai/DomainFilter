package com.example.demo.service;

import com.example.demo.config.DomainAccessProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DomainAccessService {

    private final DomainAccessProperties props;

    public boolean isAccessAllowed(String host, String path) {

        System.out.println("CONFIG: " + props.getFilterDomains() + " | " + props.getFilterPaths());

        if (!props.getFilterDomains().contains(host)) {
            return true; // internal domain → allow all
        }

        return props.getFilterPaths()
                .stream()
                .anyMatch(path::startsWith);
    }
}
