package org.transactionaggregator.modules.fileModule;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.transactionaggregator.domain.CategorisedTransactionEntity;
import org.transactionaggregator.domain.IngestedFileEntity;
import org.transactionaggregator.domain.TransactionEntity;
import org.transactionaggregator.enums.FileProcessingStatus;
import org.transactionaggregator.enums.TransactionCategory;
import org.transactionaggregator.modules.transactionProcessingModule.TransactionProcessingService;
import org.transactionaggregator.persistance.CategorisedTransactionRepository;
import org.transactionaggregator.persistance.IngestedFileRepository;
import org.transactionaggregator.persistance.TransactionRepository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class FileProcessingService {

    private final TransactionProcessingService processingService;
    private final TransactionRepository txnRepo;
    private final IngestedFileRepository fileRepo;

    private final Path root = Paths.get("mock-s3-bucket");

    public FileProcessingService(TransactionProcessingService processingService,
                                 TransactionRepository txnRepo,
                                 IngestedFileRepository fileRepo) {
        this.processingService = processingService;
        this.txnRepo = txnRepo;
        this.fileRepo = fileRepo;
    }

    @Transactional
    public void processFile(IngestedFileEntity file, UUID clientId) {
        try {
            file.setStatus(FileProcessingStatus.PROCESSING);
            fileRepo.save(file);

            Path path = root.resolve(file.getFileName());
            List<String> lines = Files.readAllLines(path).stream().skip(1).toList();

            for (String line : lines) {
                String[] parts = line.split(",");

                // Build a raw transaction entity
                TransactionEntity txn = new TransactionEntity(
                        parts[0],                              // txnType
                        Integer.parseInt(parts[1]),            // txnAmount
                        LocalDate.parse(parts[2]),             // txnDate
                        parts[3],                               // txnStatus
                        parts[4],                               // merchant
                        file
                );

                // Process via BLL
                processingService.processTransaction(txn, clientId);
            }

            file.setStatus(FileProcessingStatus.PROCESSED);
        } catch (Exception e) {
            file.setStatus(FileProcessingStatus.FAILED);
            e.printStackTrace();
        }

        fileRepo.save(file);
    }

    public void processFile(IngestedFileEntity ingestedFileEntity) {
    }
}

