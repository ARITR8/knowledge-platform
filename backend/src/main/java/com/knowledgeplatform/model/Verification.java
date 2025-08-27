package com.knowledgeplatform.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "verifications")
@EntityListeners(AuditingEntityListener.class)
public class Verification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id")
    private Content content;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expert_id")
    private User expert;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private VerificationStatus status;
    
    @Column(columnDefinition = "TEXT")
    private String comments;
    
    private Integer confidenceScore;
    
    @Column(columnDefinition = "TEXT")
    private String evidence;
    
    private String blockchainTxHash;
    
    private Boolean isRewarded = false;
    
    private Integer rewardAmount = 0;
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    // Constructors
    public Verification() {}
    
    public Verification(Content content, User expert, VerificationStatus status) {
        this.content = content;
        this.expert = expert;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Content getContent() {
        return content;
    }
    
    public void setContent(Content content) {
        this.content = content;
    }
    
    public User getExpert() {
        return expert;
    }
    
    public void setExpert(User expert) {
        this.expert = expert;
    }
    
    public VerificationStatus getStatus() {
        return status;
    }
    
    public void setStatus(VerificationStatus status) {
        this.status = status;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
    
    public Integer getConfidenceScore() {
        return confidenceScore;
    }
    
    public void setConfidenceScore(Integer confidenceScore) {
        this.confidenceScore = confidenceScore;
    }
    
    public String getEvidence() {
        return evidence;
    }
    
    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }
    
    public String getBlockchainTxHash() {
        return blockchainTxHash;
    }
    
    public void setBlockchainTxHash(String blockchainTxHash) {
        this.blockchainTxHash = blockchainTxHash;
    }
    
    public Boolean getIsRewarded() {
        return isRewarded;
    }
    
    public void setIsRewarded(Boolean isRewarded) {
        this.isRewarded = isRewarded;
    }
    
    public Integer getRewardAmount() {
        return rewardAmount;
    }
    
    public void setRewardAmount(Integer rewardAmount) {
        this.rewardAmount = rewardAmount;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // Helper methods
    public boolean isApproved() {
        return status == VerificationStatus.APPROVED;
    }
    
    public boolean isRejected() {
        return status == VerificationStatus.REJECTED;
    }
    
    public boolean isDisputed() {
        return status == VerificationStatus.DISPUTED;
    }
    
    public void markAsRewarded() {
        this.isRewarded = true;
    }
    
    public boolean hasEvidence() {
        return evidence != null && !evidence.trim().isEmpty();
    }
    
    public boolean hasComments() {
        return comments != null && !comments.trim().isEmpty();
    }
}
