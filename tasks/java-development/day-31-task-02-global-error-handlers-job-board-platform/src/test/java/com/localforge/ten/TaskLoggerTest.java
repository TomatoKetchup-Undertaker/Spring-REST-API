package com.localforge.ten;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TaskLoggerTest {
    @Test void logsAndReturnsFailureInsteadOfLeakingRuntimeErrors() {
        assertFalse(TaskLogger.runSafely("test failure", () -> { throw new IllegalArgumentException("bad input"); }));
        assertTrue(TaskLogger.runSafely("valid operation", () -> { }));
    }
}
