package org.transactionaggregator.scheduled;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.transactionaggregator.domain.IngestedFileEntity;
import org.transactionaggregator.enums.FileProcessingStatus;
import org.transactionaggregator.modules.fileModule.FileProcessingService;
import org.transactionaggregator.persistance.IngestedFileRepository;

import java.util.List;

@Component
@EnableScheduling
public class FileProcessingScheduler {

    private final IngestedFileRepository fileRepo;
    private final FileProcessingService processingService;

    public FileProcessingScheduler(IngestedFileRepository fileRepo,
                                   FileProcessingService processingService) {
        this.fileRepo = fileRepo;
        this.processingService = processingService;
    }

    @Scheduled(fixedDelay = 30000)
    public void processPendingFiles() {
        List<IngestedFileEntity> files = fileRepo.findByStatus(FileProcessingStatus.PENDING);
        files.forEach(processingService::processFile);
    }
}
