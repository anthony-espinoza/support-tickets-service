package com.litethinking.support.tickets.unit;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import com.litethinking.support.tickets.api.dto.CreateTicketRequest;
import com.litethinking.support.tickets.enums.Priority;
import com.litethinking.support.tickets.repository.TicketRepository;
import com.litethinking.support.tickets.repository.entity.TicketEntity;
import com.litethinking.support.tickets.service.TicketService;

import static org.assertj.core.api.Assertions.*;

public class TicketServiceTest {

    @Test
    void create_shouldSaveTicket() {
        TicketRepository repo = mock(TicketRepository.class);
        TicketService service = new TicketService(repo);

        var req = new CreateTicketRequest("test@example.com", "Test ticket", "Test description", Priority.HIGH);

        var resp = service.create(req);

        assertThat(resp.customerEmail()).isEqualTo("test@example.com");
        assertThat(resp.subject()).isEqualTo("Test ticket");
        assertThat(resp.description()).isEqualTo("Test description");
        assertThat(resp.priority()).isEqualTo("HIGH");
        assertThat(resp.createdAt()).isNotNull();
        assertThat(resp.updatedAt()).isNotNull();
        verify(repo, times(1)).save(any(TicketEntity.class));
    }
}
