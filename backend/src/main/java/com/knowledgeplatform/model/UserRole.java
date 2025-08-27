package com.knowledgeplatform.model;

public enum UserRole {
    USER,           // Regular user who can submit content for verification
    EXPERT,         // Domain expert who can verify content
    MODERATOR,      // Can moderate content and manage users
    ADMIN           // Full system administrator
}
