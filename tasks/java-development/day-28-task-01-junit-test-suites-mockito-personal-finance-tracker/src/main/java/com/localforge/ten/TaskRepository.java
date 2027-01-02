package com.localforge.ten;

import java.util.Optional;

public interface TaskRepository {
    Optional<TaskRecord> findById(String id);
    TaskRecord save(TaskRecord task);
}
