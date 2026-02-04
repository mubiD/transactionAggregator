package org.transactionaggregator.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.transactionaggregator.domain.IngestedFileEntity;
import org.transactionaggregator.enums.FileProcessingStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IngestedFileRepository extends JpaRepository<IngestedFileEntity, UUID> {
    Optional<IngestedFileEntity> findByFileName(String fileName);
    List<IngestedFileEntity> findByStatus(FileProcessingStatus status);
}
