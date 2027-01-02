package com.localforge.ten;

import java.util.logging.Level;
import java.util.logging.Logger;

public final class TaskLogger {
    private static final Logger LOGGER = Logger.getLogger(TaskLogger.class.getName());
    private TaskLogger() {}
    public static boolean runSafely(String operation, Runnable action) {
        try { action.run(); return true; }
        catch (RuntimeException error) {
            LOGGER.log(Level.SEVERE, "Operation failed: " + operation, error);
            return false;
        }
    }
}
