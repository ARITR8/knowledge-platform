package com.knowledgeplatform.model;

public enum UserStatus {
    ACTIVE,         // User account is active and can use the platform
    INACTIVE,       // User account is temporarily disabled
    SUSPENDED,      // User account is suspended due to violations
    PENDING,        // User account is pending approval (for experts)
    BANNED          // User account is permanently banned
}
