package org.transactionaggregator.modules.kafkaConsumerModule;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.transactionaggregator.DTO.IncomingTransactionMessage;
import org.transactionaggregator.domain.TransactionEntity;
import org.transactionaggregator.modules.transactionProcessingModule.TransactionProcessingService;

import java.time.LocalDate;

@Service
public class KafkaTransactionConsumer {

    private final TransactionProcessingService processingService;

    public KafkaTransactionConsumer(TransactionProcessingService processingService) {
        this.processingService = processingService;
    }

    @KafkaListener(topics = "incoming-transaction-topic", groupId = "transaction-aggregator")
    public void consume(IncomingTransactionMessage message) {
        try {
            // Map DTO -> TransactionEntity
            TransactionEntity txn = new TransactionEntity(
                    message.getTransactionType(),
                    message.getAmount(),
                    LocalDate.parse(message.getDate()),
                    message.getStatus(),
                    message.getMerchant(),
                    null // no file, Kafka source
            );

            // Pass through the BLL
            processingService.processTransaction(txn, message.getClientId());

        } catch (Exception e) {
            // Log and possibly send to DLQ
            e.printStackTrace();
        }
    }
}
