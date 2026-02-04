package org.transactionaggregator.unitTests.modules.clientService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.transactionaggregator.domain.ClientEntity;
import org.transactionaggregator.enums.ClientStatus;
import org.transactionaggregator.modules.clientModule.ClientService;
import org.transactionaggregator.persistance.ClientRepository;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ClientServiceTest {

    @Mock
    private ClientRepository repository;

    @InjectMocks
    private ClientService clientService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateClientSuccessfully() {
        ClientEntity input = new ClientEntity(
                "CIF123",
                "John",
                "Doe",
                ClientStatus.GOOD_STANDING
        );

        when(repository.save(any(ClientEntity.class))).thenAnswer(invocation -> {
            ClientEntity saved = invocation.getArgument(0);
            saved.setId(UUID.randomUUID());
            return saved;
        });

        ClientEntity result = clientService.createClient(input);

        assertThat(result.getId()).isNotNull();
        assertThat(result.getCifNumber()).isEqualTo("CIF123");
        assertThat(result.getClientStatus()).isEqualTo(ClientStatus.GOOD_STANDING);
        assertThat(result.getCreatedAt()).isNotNull();

        verify(repository, times(1)).save(any(ClientEntity.class));
    }

    @Test
    void shouldResetIdBeforeSaving() {
        ClientEntity input = new ClientEntity(
                "CIF999",
                "Alice",
                "Smith",
                ClientStatus.GOOD_STANDING
        );
        input.setId(UUID.randomUUID()); // simulate malicious/incorrect input

        when(repository.save(any(ClientEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        clientService.createClient(input);

        ArgumentCaptor<ClientEntity> captor = ArgumentCaptor.forClass(ClientEntity.class);
        verify(repository).save(captor.capture());

        assertThat(captor.getValue().getId()).isNull();
    }

    @Test
    void shouldSetCreatedAtOnCreate() {
        ClientEntity input = new ClientEntity(
                "CIF777",
                "Bob",
                "Marley",
                ClientStatus.GOOD_STANDING
        );
        input.setCreatedAt(null);

        when(repository.save(any(ClientEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ClientEntity result = clientService.createClient(input);

        assertThat(result.getCreatedAt()).isNotNull();
        assertThat(result.getCreatedAt()).isBeforeOrEqualTo(Instant.now());
    }
}
