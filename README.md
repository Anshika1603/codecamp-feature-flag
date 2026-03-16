# Feature Flag Demo

This project demonstrates a simple feature flag system in Spring Boot.

## Feature Flags

| Flag | Type | Description |
|-----|------|-------------|
| newMessageEnabled | boolean | Enables new message feature |
| messageType | string | Controls message tone |

## Endpoint

GET /message

Response changes depending on feature flags.

## Run

mvn spring-boot:run
