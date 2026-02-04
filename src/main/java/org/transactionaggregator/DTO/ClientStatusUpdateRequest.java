package org.transactionaggregator.DTO;

import org.transactionaggregator.enums.ClientStatus;

public class ClientStatusUpdateRequest {
    private ClientStatus clientStatus;

    public ClientStatus getClientStatus() {
        return clientStatus;
    }

    public void setClientStatus(ClientStatus clientStatus) {
        this.clientStatus = clientStatus;
    }
}

