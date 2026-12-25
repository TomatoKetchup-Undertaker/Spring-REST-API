package com.localforge.ten;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskApplicationTest {
    @Test void reportsTheInstalledJavaToolchain() {
        assertTrue(TaskApplication.environmentSummary().contains("Java " + Runtime.version().feature()));
        assertTrue(Runtime.version().feature() >= 17);
    }
}
