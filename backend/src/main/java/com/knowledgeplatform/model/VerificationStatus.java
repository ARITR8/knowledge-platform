package com.knowledgeplatform.model;

public enum VerificationStatus {
    PENDING,        // Verification is pending review
    APPROVED,       // Content has been approved by expert
    REJECTED,       // Content has been rejected by expert
    DISPUTED,       // Verification is disputed
    INSUFFICIENT,   // Insufficient information to verify
    EXPIRED         // Verification has expired
}
