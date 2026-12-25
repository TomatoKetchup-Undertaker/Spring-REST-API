package com.localforge.ten;

import java.util.Objects;

public final class TaskService {
    private final TaskRepository repository;
    public TaskService(TaskRepository repository) { this.repository = Objects.requireNonNull(repository); }
    public TaskRecord get(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        return repository.findById(id.trim()).orElseThrow(() -> new TaskNotFoundException(id));
    }
    public TaskRecord create(String id, String name) { return repository.save(new TaskRecord(id, name)); }
}
