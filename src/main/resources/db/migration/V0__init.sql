CREATE TABLE client (
                        id UUID PRIMARY KEY,
                        cif_number VARCHAR(15) NOT NULL UNIQUE,
                        first_name VARCHAR(50) NOT NULL,
                        last_name VARCHAR(50) NOT NULL,
                        client_status VARCHAR(20) NOT NULL,
                        created_at TIMESTAMP NOT NULL
);

-- Index to speed up lookups by CIF (used for uniqueness checks and searches)
CREATE INDEX idx_client_cif_number ON client(cif_number);

-- Index for status filtering (useful for payment eligibility, reporting, etc.)
CREATE INDEX idx_client_status ON client(client_status);

-- Optional but useful for audit/report queries
CREATE INDEX idx_client_created_at ON client(created_at);

-- INGESTED FILE METADATA
CREATE TABLE ingested_file (
                               id UUID PRIMARY KEY,
                               file_name VARCHAR(255) UNIQUE NOT NULL,
                               content_type VARCHAR(100) NOT NULL,
                               uploaded_at TIMESTAMP NOT NULL,
                               status VARCHAR(50) NOT NULL
);

CREATE INDEX idx_ingested_file_status
    ON ingested_file(status);

CREATE INDEX idx_ingested_file_uploaded_at
    ON ingested_file(uploaded_at);

-- RAW TRANSACTION RECORDS
CREATE TABLE transaction_record (
                                    id UUID PRIMARY KEY,
                                    txn_type VARCHAR(50),
                                    txn_amount INT,
                                    txn_date DATE,
                                    txn_status VARCHAR(50),
                                    merchant VARCHAR(255),
                                    file_id UUID NOT NULL REFERENCES ingested_file(id)
);

CREATE INDEX idx_transaction_file_id
    ON transaction_record(file_id);

CREATE INDEX idx_transaction_date
    ON transaction_record(txn_date);

CREATE INDEX idx_transaction_type
    ON transaction_record(txn_type);

CREATE INDEX idx_transaction_status
    ON transaction_record(txn_status);

-- CATEGORISED TRANSACTIONS
CREATE TABLE categorised_transaction (
                                         id UUID PRIMARY KEY,
                                         transaction_id UUID UNIQUE NOT NULL REFERENCES transaction_record(id),
                                         category VARCHAR(50) NOT NULL
);

CREATE INDEX idx_categorised_transaction_category
    ON categorised_transaction(category);

-- PERFORMANCE INDEX
CREATE INDEX idx_txn_date_type
    ON transaction_record(txn_date, txn_type);
