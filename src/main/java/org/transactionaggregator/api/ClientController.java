package org.transactionaggregator.api;

import org.springframework.web.bind.annotation.*;
import org.transactionaggregator.DTO.ClientStatusUpdateRequest;
import org.transactionaggregator.domain.ClientEntity;
import org.transactionaggregator.modules.clientModule.ClientService;

import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ClientEntity create(@RequestBody ClientEntity client) {
        return clientService.createClient(client);
    }

    @GetMapping("/{id}")
    public ClientEntity get(@PathVariable UUID id) {
        return clientService.getClient(id);
    }

    @PatchMapping("/{id}/status")
    public ClientEntity updateStatus(@PathVariable UUID id,
                                     @RequestBody ClientStatusUpdateRequest request) {
        return clientService.updateClientStatus(id, request.getClientStatus());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        clientService.deleteClient(id);
    }
}

