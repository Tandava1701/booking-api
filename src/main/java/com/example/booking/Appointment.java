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

    @Column(nullable = false)
    private String phoneNumber;

    // unique: the database blocks two bookings of one slot, even at the same moment
    @Column(nullable = false, unique = true)
    private LocalDateTime startTime;

    protected Appointment() {}

    public Appointment(String customerName, String phoneNumber, LocalDateTime startTime) {
        update(customerName, phoneNumber, startTime);
    }

    // Retain the existing constructor for source compatibility.
    public Appointment(String customerName, LocalDateTime startTime) {
        update(customerName, "", startTime);
    }

    public void update(String customerName, LocalDateTime startTime) {
        update(customerName, this.phoneNumber, startTime);
    }

    public void update(String customerName, String phoneNumber, LocalDateTime startTime) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.startTime = startTime;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public LocalDateTime getStartTime() { return startTime; }
}
