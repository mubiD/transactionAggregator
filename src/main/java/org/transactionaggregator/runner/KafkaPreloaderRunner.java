package org.transactionaggregator.runner;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.kafka.core.KafkaTemplate;
import org.transactionaggregator.DTO.IncomingTransactionMessage;
import org.transactionaggregator.utils.KafkaMessageGenerator;

@Component
public class KafkaPreloaderRunner {

    private final KafkaTemplate<String, IncomingTransactionMessage> kafkaTemplate;

    public KafkaPreloaderRunner(KafkaTemplate<String, IncomingTransactionMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void preload() {
        KafkaMessageGenerator generator = new KafkaMessageGenerator(kafkaTemplate);

        // Generate 1500 dynamic messages
        generator.generateAndSend(1500);
    }
}
