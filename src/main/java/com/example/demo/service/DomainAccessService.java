package com.example.demo.service;

import com.example.demo.config.DomainAccessProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DomainAccessService {

    private final DomainAccessProperties props;

    public boolean isAccessAllowed(String host, String path) {

        System.out.println("CONFIG: " + props.getAllowedDomains() + " | " + props.getAllowedPaths());

        if (!props.getAllowedDomains().contains(host)) {
            return true; // internal domain → allow all
        }

        return props.getAllowedPaths()
                .stream()
                .anyMatch(path::startsWith);
    }
}
