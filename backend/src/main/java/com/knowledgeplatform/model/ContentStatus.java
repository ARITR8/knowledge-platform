package com.knowledgeplatform.model;

public enum ContentStatus {
    PENDING,        // Content is waiting for verification
    IN_REVIEW,      // Content is being reviewed by experts
    VERIFIED,       // Content has been verified and approved
    REJECTED,       // Content has been rejected
    DISPUTED,       // Content verification is disputed
    EXPIRED,        // Content verification has expired
    ARCHIVED        // Content has been archived
}
