package com.nashtech.featureflag.controller;

import com.nashtech.featureflag.config.FeatureFlagConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private final FeatureFlagConfig featureFlagConfig;

    public MessageController(FeatureFlagConfig featureFlagConfig) {
        this.featureFlagConfig = featureFlagConfig;
    }

    @GetMapping("/message")
    public String getMessage() {

        if (!featureFlagConfig.isNewMessageEnabled()) {
            return "Old feature message";
        }

        switch (featureFlagConfig.getMessageType()) {

            case "friendly":
                return "Hey there! Welcome to our application";

            case "formal":
                return "Welcome to our application.";

            default:
                return "Hello user";
        }
    }
}