package com.localforge.ten;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonHierarchyTest {
    @Test void usesPolymorphismAcrossTheSharedBusinessContract() {
        List<Person> people = List.of(new Student("S1", "Asha", "Data"), new StaffMember("E1", "Ravi", "Library"));
        assertTrue(people.get(0).describe().startsWith("Student"));
        assertTrue(people.get(1).describe().startsWith("Staff"));
    }

    @Test void encapsulatesValuesAndRejectsInvalidInput() {
        Student student = new Student("S1", "Asha", "Data");
        assertEquals("Asha", student.name());
        assertThrows(IllegalArgumentException.class, () -> new Student("S2", " ", "Data"));
    }
}
