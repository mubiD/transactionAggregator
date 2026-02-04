package org.transactionaggregator.modules.clientModule;

import org.springframework.stereotype.Service;
import org.transactionaggregator.domain.ClientEntity;
import org.transactionaggregator.enums.ClientStatus;
import org.transactionaggregator.persistance.ClientRepository;

import java.time.Instant;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public ClientEntity createClient(ClientEntity client) {
        client.setId(null);
        client.setCreatedAt(Instant.now());
        return repository.save(client);
    }

    public ClientEntity getClient(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));
    }

    public ClientEntity updateClientStatus(UUID id, ClientStatus newStatus) {
        ClientEntity existing = getClient(id);

        if (existing.getClientStatus() == newStatus) {
            return existing; // no change needed
        }

        // Only allow switching between GOOD <-> BAD
        existing.setClientStatus(newStatus);

        return repository.save(existing);
    }

    public void deleteClient(UUID id) {
        ClientEntity client = getClient(id);
        repository.delete(client);
    }
}

