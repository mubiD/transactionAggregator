package org.transactionaggregator.utils;

import org.springframework.kafka.core.KafkaTemplate;
import org.transactionaggregator.DTO.IncomingTransactionMessage;

import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

public class KafkaMessageGenerator {

    private final KafkaTemplate<String, IncomingTransactionMessage> kafkaTemplate;
    private final Random random = new Random();

    public KafkaMessageGenerator(KafkaTemplate<String, IncomingTransactionMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Generate N mock transactions and send to Kafka dynamically
     */
    public void generateAndSend(int count) {
        for (int i = 0; i < count; i++) {
            IncomingTransactionMessage msg = createRandomTransaction();
            kafkaTemplate.send("incoming-transaction-topic", msg);
        }

        System.out.println("Preloaded " + count + " dynamic transactions into Kafka");
    }

    private IncomingTransactionMessage createRandomTransaction() {
        IncomingTransactionMessage msg = new IncomingTransactionMessage();

        // Randomly pick transaction type
        String[] txnTypes = {"DEBIT", "APP", "CARDLESS"};
        msg.setTransactionType(txnTypes[random.nextInt(txnTypes.length)]);

        // Random amount
        msg.setAmount(random.nextInt(1000) + 1);

        // Random date within last 30 days
        msg.setDate(LocalDate.now().minusDays(random.nextInt(30)).toString());

        // Random status
        String[] statuses = {"SUCCESS", "FAILED", "PENDING"};
        msg.setStatus(statuses[random.nextInt(statuses.length)]);

        // Random merchant
        String[] merchants = {"Netflix", "Uber", "Spotify", "Shoprite", "Amazon"};
        msg.setMerchant(merchants[random.nextInt(merchants.length)]);

        // Random client UUID (simulate 100 clients)
        UUID clientId = UUID.nameUUIDFromBytes(("client-" + random.nextInt(100)).getBytes());
        msg.setClientId(clientId);

        return msg;
    }
}
