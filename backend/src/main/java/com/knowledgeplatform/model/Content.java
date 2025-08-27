package com.knowledgeplatform.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "content")
@EntityListeners(AuditingEntityListener.class)
public class Content {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String content;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private Domain domain;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private ContentType contentType;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private ContentStatus status = ContentStatus.PENDING;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "submitted_by")
    private User submittedBy;
    
    @Column(columnDefinition = "TEXT")
    private String sourceUrl;
    
    private String ipfsHash;
    
    private String blockchainTxHash;
    
    @Column(columnDefinition = "TEXT")
    private String metadata;
    
    private Double aiConfidenceScore;
    
    private Integer expertVerificationCount = 0;
    
    private Integer requiredExpertCount = 3;
    
    private Double consensusThreshold = 0.7;
    
    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Verification> verifications = new ArrayList<>();
    
    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Comment> comments = new ArrayList<>();
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    // Constructors
    public Content() {}
    
    public Content(String title, String content, Domain domain, ContentType contentType, User submittedBy) {
        this.title = title;
        this.content = content;
        this.domain = domain;
        this.contentType = contentType;
        this.submittedBy = submittedBy;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public Domain getDomain() {
        return domain;
    }
    
    public void setDomain(Domain domain) {
        this.domain = domain;
    }
    
    public ContentType getContentType() {
        return contentType;
    }
    
    public void setContentType(ContentType contentType) {
        this.contentType = contentType;
    }
    
    public ContentStatus getStatus() {
        return status;
    }
    
    public void setStatus(ContentStatus status) {
        this.status = status;
    }
    
    public User getSubmittedBy() {
        return submittedBy;
    }
    
    public void setSubmittedBy(User submittedBy) {
        this.submittedBy = submittedBy;
    }
    
    public String getSourceUrl() {
        return sourceUrl;
    }
    
    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }
    
    public String getIpfsHash() {
        return ipfsHash;
    }
    
    public void setIpfsHash(String ipfsHash) {
        this.ipfsHash = ipfsHash;
    }
    
    public String getBlockchainTxHash() {
        return blockchainTxHash;
    }
    
    public void setBlockchainTxHash(String blockchainTxHash) {
        this.blockchainTxHash = blockchainTxHash;
    }
    
    public String getMetadata() {
        return metadata;
    }
    
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }
    
    public Double getAiConfidenceScore() {
        return aiConfidenceScore;
    }
    
    public void setAiConfidenceScore(Double aiConfidenceScore) {
        this.aiConfidenceScore = aiConfidenceScore;
    }
    
    public Integer getExpertVerificationCount() {
        return expertVerificationCount;
    }
    
    public void setExpertVerificationCount(Integer expertVerificationCount) {
        this.expertVerificationCount = expertVerificationCount;
    }
    
    public Integer getRequiredExpertCount() {
        return requiredExpertCount;
    }
    
    public void setRequiredExpertCount(Integer requiredExpertCount) {
        this.requiredExpertCount = requiredExpertCount;
    }
    
    public Double getConsensusThreshold() {
        return consensusThreshold;
    }
    
    public void setConsensusThreshold(Double consensusThreshold) {
        this.consensusThreshold = consensusThreshold;
    }
    
    public List<Verification> getVerifications() {
        return verifications;
    }
    
    public void setVerifications(List<Verification> verifications) {
        this.verifications = verifications;
    }
    
    public List<Comment> getComments() {
        return comments;
    }
    
    public void setComments(List<Comment> comments) {
        this.comments = comments;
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
    public void addVerification(Verification verification) {
        this.verifications.add(verification);
        verification.setContent(this);
        this.expertVerificationCount++;
    }
    
    public void addComment(Comment comment) {
        this.comments.add(comment);
        comment.setContent(this);
    }
    
    public boolean isVerified() {
        return status == ContentStatus.VERIFIED;
    }
    
    public boolean isRejected() {
        return status == ContentStatus.REJECTED;
    }
    
    public boolean isPending() {
        return status == ContentStatus.PENDING;
    }
    
    public boolean hasEnoughExpertVerifications() {
        return expertVerificationCount >= requiredExpertCount;
    }
    
    public double getVerificationScore() {
        if (verifications.isEmpty()) {
            return 0.0;
        }
        
        long approvedCount = verifications.stream()
                .filter(v -> v.getStatus() == VerificationStatus.APPROVED)
                .count();
        
        return (double) approvedCount / verifications.size();
    }
    
    public boolean meetsConsensusThreshold() {
        return getVerificationScore() >= consensusThreshold;
    }
}
