package com.localforge.ten;

public final class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String id) { super("Task '" + id + "' was not found."); }
}
