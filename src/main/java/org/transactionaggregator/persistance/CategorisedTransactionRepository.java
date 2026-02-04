package org.transactionaggregator.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.transactionaggregator.domain.CategorisedTransactionEntity;

import java.util.UUID;

@Repository
public interface CategorisedTransactionRepository extends JpaRepository<CategorisedTransactionEntity, UUID> {
}
