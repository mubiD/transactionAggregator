package org.transactionaggregator.DTO;

import java.time.LocalDate;
import java.util.UUID;

public class CreateTransactionRequest {

    private UUID clientId;
    private String txnType;
    private int txnAmount;
    private LocalDate txnDate;
    private String txnStatus;
    private String merchant;

    public UUID getClientId() { return clientId; }
    public void setClientId(UUID clientId) { this.clientId = clientId; }

    public String getTxnType() { return txnType; }
    public void setTxnType(String txnType) { this.txnType = txnType; }

    public int getTxnAmount() { return txnAmount; }
    public void setTxnAmount(int txnAmount) { this.txnAmount = txnAmount; }

    public LocalDate getTxnDate() { return txnDate; }
    public void setTxnDate(LocalDate txnDate) { this.txnDate = txnDate; }

    public String getTxnStatus() { return txnStatus; }
    public void setTxnStatus(String txnStatus) { this.txnStatus = txnStatus; }

    public String getMerchant() { return merchant; }
    public void setMerchant(String merchant) { this.merchant = merchant; }
}

