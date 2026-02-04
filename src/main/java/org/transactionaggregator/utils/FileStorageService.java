package org.transactionaggregator.utils;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.transactionaggregator.domain.IngestedFileEntity;
import org.transactionaggregator.persistance.IngestedFileRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {

    private final Path root = Paths.get("mock-s3-bucket");
    private final IngestedFileRepository fileRepository;

    public FileStorageService(IngestedFileRepository fileRepository) throws IOException {
        this.fileRepository = fileRepository;
        Files.createDirectories(root);
    }

    public void store(MultipartFile file) throws IOException {
        validate(file);

        Path destination = root.resolve(file.getOriginalFilename());
        Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        IngestedFileEntity entity = new IngestedFileEntity(
                file.getOriginalFilename(),
                file.getContentType()
        );

        fileRepository.save(entity);
    }

    private void validate(MultipartFile file) {
        if (!file.getOriginalFilename().endsWith(".csv")) {
            throw new IllegalArgumentException("Only CSV files allowed");
        }
    }
}

