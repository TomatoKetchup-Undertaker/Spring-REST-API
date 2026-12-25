package com.localforge.ten;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class ErrorDemoController {
    @GetMapping("/{id}") public String get(@PathVariable String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        if (!"demo".equalsIgnoreCase(id)) throw new TaskNotFoundException(id);
        return "demo";
    }
}
