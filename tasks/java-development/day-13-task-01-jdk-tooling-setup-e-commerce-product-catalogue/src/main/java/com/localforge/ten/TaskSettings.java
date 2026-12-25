package com.localforge.ten;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TaskSettings {
    private TaskSettings() {}
    public static int targetRecords() {
        Properties properties = new Properties();
        try (InputStream input = TaskSettings.class.getResourceAsStream("/task.properties")) {
            if (input != null) properties.load(input);
        } catch (IOException error) { throw new IllegalStateException("Could not load task.properties", error); }
        String raw = System.getenv().getOrDefault("TASK_TARGET_RECORDS", properties.getProperty("task.target-records", "5000"));
        try {
            int rows = Integer.parseInt(raw);
            if (rows < 1 || rows > 1_000_000) throw new NumberFormatException("outside allowed range");
            return rows;
        } catch (NumberFormatException error) { throw new IllegalArgumentException("TASK_TARGET_RECORDS must be from 1 to 1000000.", error); }
    }
}
