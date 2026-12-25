package com.localforge.ten;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "appointments", indexes = @Index(name = "idx_appointment_department", columnList = "department"))
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String personName;
    @Column(nullable = false, length = 80) private String department;
    @Column(nullable = false, length = 24) private String status;
    @Column(nullable = false) private LocalDateTime appointmentDate;

    protected Appointment() {}
    public Appointment(String personName, String department, String status, LocalDateTime appointmentDate) {
        if (personName == null || personName.isBlank()) throw new IllegalArgumentException("personName is required");
        if (department == null || department.isBlank()) throw new IllegalArgumentException("department is required");
        if (status == null || status.isBlank()) throw new IllegalArgumentException("status is required");
        if (appointmentDate == null) throw new IllegalArgumentException("appointmentDate is required");
        this.personName = personName.trim(); this.department = department.trim();
        this.status = status.trim().toUpperCase(); this.appointmentDate = appointmentDate;
    }

    public Long getId() { return id; }
    public String getPersonName() { return personName; }
    public String getDepartment() { return department; }
    public String getStatus() { return status; }
    public LocalDateTime getAppointmentDate() { return appointmentDate; }
}
