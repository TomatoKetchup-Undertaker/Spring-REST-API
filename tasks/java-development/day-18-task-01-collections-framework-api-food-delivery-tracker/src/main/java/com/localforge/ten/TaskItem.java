package com.localforge.ten;

public record TaskItem(String id, String name, String category) implements Categorized {
    public TaskItem {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        if (category == null || category.isBlank()) throw new IllegalArgumentException("category must not be blank");
        id = id.trim(); name = name.trim(); category = category.trim();
    }
}
