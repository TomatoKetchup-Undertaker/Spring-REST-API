package com.localforge.ten;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {
    @Test void trimsAndNormalizesEntityFields() {
        Appointment appointment = new Appointment(" Ava ", " Cardiology ", "scheduled", LocalDateTime.now());
        assertEquals("Ava", appointment.getPersonName());
        assertEquals("Cardiology", appointment.getDepartment());
        assertEquals("SCHEDULED", appointment.getStatus());
    }

    @Test void rejectsInvalidEntityInput() {
        assertThrows(IllegalArgumentException.class, () -> new Appointment(" ", "Lab", "NEW", LocalDateTime.now()));
    }
}
