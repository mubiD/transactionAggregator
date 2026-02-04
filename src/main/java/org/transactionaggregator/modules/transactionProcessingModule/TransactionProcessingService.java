package org.transactionaggregator.modules.transactionProcessingModule;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.transactionaggregator.domain.CategorisedTransactionEntity;
import org.transactionaggregator.domain.ClientEntity;
import org.transactionaggregator.domain.TransactionEntity;
import org.transactionaggregator.enums.ClientStatus;
import org.transactionaggregator.enums.TransactionCategory;
import org.transactionaggregator.persistance.CategorisedTransactionRepository;
import org.transactionaggregator.persistance.ClientRepository;
import org.transactionaggregator.persistance.TransactionRepository;

import java.util.UUID;

@Service
public class TransactionProcessingService {

    private final TransactionRepository transactionRepository;
    private final CategorisedTransactionRepository categorisedRepository;
    private final ClientRepository clientRepository;

    public TransactionProcessingService(TransactionRepository transactionRepository,
                                        CategorisedTransactionRepository categorisedRepository,
                                        ClientRepository clientRepository) {
        this.transactionRepository = transactionRepository;
        this.categorisedRepository = categorisedRepository;
        this.clientRepository = clientRepository;
    }

    /**
     * Central entry point for processing raw transactions.
     * Accepts any transaction, validates it, checks business rules,
     * categorises it, and stores it centrally.
     */
    @Transactional
    public CategorisedTransactionEntity processTransaction(TransactionEntity txn, UUID clientId) {

        // 1️⃣ Validate transaction fields
        validateTransaction(txn);

        // 2️⃣ Check client status
        ClientEntity client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        if (client.getClientStatus() != ClientStatus.GOOD_STANDING) {
            throw new IllegalStateException("Transaction rejected: client not in good standing");
        }

        // 3️⃣ Persist raw transaction if not already saved
        if (txn.getId() == null) {
            transactionRepository.save(txn);
        }

        // 4️⃣ Categorise
        TransactionCategory category = categorise(txn.getTxnType());

        // 5️⃣ Persist categorised transaction (centralised)
        CategorisedTransactionEntity catTxn = new CategorisedTransactionEntity(txn, category);
        categorisedRepository.save(catTxn);

        return catTxn;
    }

    private void  validateTransaction(TransactionEntity txn) {
        if (txn.getTxnAmount() < 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        if (txn.getTxnType() == null || txn.getTxnType().isBlank()) {
            throw new IllegalArgumentException("Transaction type is required");
        }
        if (txn.getTxnDate() == null) {
            throw new IllegalArgumentException("Transaction date is required");
        }
    }

    private TransactionCategory categorise(String txnType) {
        String type = txnType.toLowerCase();

        if (type.contains("debit")) return TransactionCategory.DEBIT_ORDER;
        if (type.contains("app")) return TransactionCategory.APP_TRANSACTION;
        if (type.contains("cardless")) return TransactionCategory.CARDLESS_TRANSACTION;

        throw new IllegalArgumentException("Unknown transaction type: " + txnType);
    }
}
