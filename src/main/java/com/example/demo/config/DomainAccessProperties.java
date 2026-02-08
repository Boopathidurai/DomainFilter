package com.example.demo.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "app.domain-access")
@Getter
@Setter
public class DomainAccessProperties {

    private List<String> allowedDomains = new ArrayList<>();
    private List<String> allowedPaths = new ArrayList<>();

}
