package org.transactionaggregator.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import org.transactionaggregator.enums.ClientStatus;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "client")
public class ClientEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(name = "cif_number", nullable = false, unique = true, length = 15)
    private String cifNumber;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "client_status", nullable = false)
    private ClientStatus clientStatus;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected ClientEntity() {}

    public ClientEntity(String cifNumber, String firstName, String lastName, ClientStatus clientStatus) {
        this.cifNumber = cifNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.clientStatus = clientStatus;
        this.createdAt = Instant.now();
    }

    // Getters and Setters

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getCifNumber() { return cifNumber; }
    public void setCifNumber(String cifNumber) { this.cifNumber = cifNumber; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public ClientStatus getClientStatus() { return clientStatus; }
    public void setClientStatus(ClientStatus clientStatus) { this.clientStatus = clientStatus; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
