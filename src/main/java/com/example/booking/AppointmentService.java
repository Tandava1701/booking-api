package com.example.booking;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentService {
    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    public List<Appointment> findAll() {
        return repository.findAll();
    }

    public Appointment create(AppointmentRequest request) {
        checkSlot(request.startTime());
        return save(new Appointment(request.customerName(), request.phoneNumber(), request.startTime()));
    }

    public Appointment update(Long id, AppointmentRequest request) {
        checkSlot(request.startTime());
        Appointment appointment = find(id);
        appointment.update(request.customerName(), request.phoneNumber(), request.startTime());
        return save(appointment);
    }

    public void cancel(Long id) {
        repository.delete(find(id));
    }

    private Appointment find(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
    }

    private void checkSlot(LocalDateTime time) {
        if (time.getMinute() % 30 != 0 || time.getSecond() != 0 || time.getNano() != 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Use a slot like 10:00 or 10:30");
        }
    }

    private Appointment save(Appointment appointment) {
        try {
            return repository.saveAndFlush(appointment);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Slot already booked");
        }
    }
}
