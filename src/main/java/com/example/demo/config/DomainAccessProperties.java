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

    private List<String> filterDomains = new ArrayList<>();
    private List<String> filterPaths = new ArrayList<>();

}
