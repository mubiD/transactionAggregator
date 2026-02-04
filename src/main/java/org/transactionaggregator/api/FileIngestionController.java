package org.transactionaggregator.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.transactionaggregator.utils.FileStorageService;

import java.io.IOException;

@RestController
@RequestMapping("/api/files")
public class FileIngestionController {

    private final FileStorageService storageService;

    public FileIngestionController(FileStorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        storageService.store(file);
        return "File uploaded successfully";
    }
}
