package com.example.booking;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class AppointmentServiceTest {
    @Test
    void rejectsTimeOutsideSlot() {
        AppointmentRepository repository = mock(AppointmentRepository.class);
        AppointmentService service = new AppointmentService(repository);
        var request = new AppointmentRequest("Asha", "+1-555-0100", LocalDateTime.of(2030, 1, 1, 10, 15));

        assertThrows(ResponseStatusException.class, () -> service.create(request));
        verifyNoInteractions(repository);
    }
}
