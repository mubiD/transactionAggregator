package org.transactionaggregator.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "transaction_record")
public class TransactionEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String txnType;
    private int txnAmount;
    private LocalDate txnDate;
    private String txnStatus;
    private String merchant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "file_id", nullable = false)
    private IngestedFileEntity sourceFile;

    protected TransactionEntity() {}

    public TransactionEntity(String txnType, int txnAmount, LocalDate txnDate,
                             String txnStatus, String merchant, IngestedFileEntity sourceFile) {
        this.txnType = txnType;
        this.txnAmount = txnAmount;
        this.txnDate = txnDate;
        this.txnStatus = txnStatus;
        this.merchant = merchant;
        this.sourceFile = sourceFile;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTxnType() { return txnType; }
    public void setTxnType(String txnType) { this.txnType = txnType; }

    public int getTxnAmount() { return txnAmount; }
    public void setTxnAmount(int txnAmount) { this.txnAmount = txnAmount; }

    public LocalDate getTxnDate() { return txnDate; }
    public void setTxnDate(LocalDate txnDate) { this.txnDate = txnDate; }

    public String getTxnStatus() { return txnStatus; }
    public void setTxnStatus(String txnStatus) { this.txnStatus = txnStatus; }

    public String getMerchant() { return merchant; }
    public void setMerchant(String merchant) { this.merchant = merchant; }

    public IngestedFileEntity getSourceFile() { return sourceFile; }
    public void setSourceFile(IngestedFileEntity sourceFile) { this.sourceFile = sourceFile; }
}


