package com.localforge.ten;

public record TaskRecord(String id, String name) {
    public TaskRecord {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        id = id.trim(); name = name.trim();
    }
}
