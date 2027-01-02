package com.localforge.ten;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repository;
    @InjectMocks TaskService service;

    @Test void returnsTheRepositoryRecordAndVerifiesTheCall() {
        TaskRecord task = new TaskRecord("T1", "Prepare report");
        when(repository.findById("T1")).thenReturn(Optional.of(task));
        assertEquals(task, service.get("T1"));
        verify(repository).findById("T1");
    }

    @Test void reportsMissingAndInvalidIds() {
        when(repository.findById("missing")).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> service.get("missing"));
        assertThrows(IllegalArgumentException.class, () -> service.get(" "));
    }
}
