package org.transactionaggregator.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import org.transactionaggregator.enums.FileProcessingStatus;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ingested_file")
public class IngestedFileEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(nullable = false, unique = true)
    private String fileName;

    @Column(nullable = false)
    private String contentType;

    @Column(nullable = false)
    private Instant uploadedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FileProcessingStatus status;

    protected IngestedFileEntity() {}

    public IngestedFileEntity(String fileName, String contentType) {
        this.fileName = fileName;
        this.contentType = contentType;
        this.uploadedAt = Instant.now();
        this.status = FileProcessingStatus.PENDING;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public Instant getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(Instant uploadedAt) { this.uploadedAt = uploadedAt; }

    public FileProcessingStatus getStatus() { return status; }
    public void setStatus(FileProcessingStatus status) { this.status = status; }
}


