package com.example.booking;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    // unique: the database blocks two bookings of one slot, even at the same moment
    @Column(nullable = false, unique = true)
    private LocalDateTime startTime;

    protected Appointment() {}

    public Appointment(String customerName, LocalDateTime startTime) {
        update(customerName, startTime);
    }

    public void update(String customerName, LocalDateTime startTime) {
        this.customerName = customerName;
        this.startTime = startTime;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public LocalDateTime getStartTime() { return startTime; }
}
