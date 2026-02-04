package org.transactionaggregator.api;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.transactionaggregator.DTO.CreateTransactionRequest;
import org.transactionaggregator.domain.CategorisedTransactionEntity;
import org.transactionaggregator.domain.TransactionEntity;
import org.transactionaggregator.modules.transactionProcessingModule.TransactionProcessingService;


@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionProcessingService processingService;

    public TransactionController(TransactionProcessingService processingService) {
        this.processingService = processingService;
    }

    @PostMapping
    @Transactional
    public CategorisedTransactionEntity createTransaction(@RequestBody CreateTransactionRequest request) {

        // Build raw transaction (no DB save yet)
        TransactionEntity txn = new TransactionEntity(
                request.getTxnType(),
                request.getTxnAmount(),
                request.getTxnDate(),
                request.getTxnStatus(),
                request.getMerchant(),
                null // no file if manually created
        );

        // Pass to BLL for validation, client check, categorisation
        return processingService.processTransaction(txn, request.getClientId());
    }
}

