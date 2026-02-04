package org.transactionaggregator.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import org.transactionaggregator.enums.TransactionCategory;

import java.util.UUID;

@Entity
@Table(name = "categorised_transaction")
public class CategorisedTransactionEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @OneToOne
    @JoinColumn(name = "transaction_id", nullable = false, unique = true)
    private TransactionEntity transaction;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionCategory category;

    protected CategorisedTransactionEntity() {}

    public CategorisedTransactionEntity(TransactionEntity transaction, TransactionCategory category) {
        this.transaction = transaction;
        this.category = category;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public TransactionEntity getTransaction() { return transaction; }
    public void setTransaction(TransactionEntity transaction) { this.transaction = transaction; }

    public TransactionCategory getCategory() { return category; }
    public void setCategory(TransactionCategory category) { this.category = category; }
}

