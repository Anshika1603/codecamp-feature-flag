package com.nashtech.featureflag.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "feature-flags")
@Getter
@Setter
public class FeatureFlagConfig {

    private boolean newMessageEnabled;
    private String messageType;
}