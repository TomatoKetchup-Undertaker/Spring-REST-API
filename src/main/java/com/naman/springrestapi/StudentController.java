
package com.naman.springrestapi;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class StudentController {

    @GetMapping("/student")
    public ResponseEntity<String> getStudent(
            @RequestParam(defaultValue = "Naman") String name,
            @RequestParam(defaultValue = "20") int age) {

        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Error: Name cannot be empty.");
        }

        if (age <= 0 || age > 120) {
            return ResponseEntity.badRequest()
                    .body("Error: Age must be between 1 and 120.");
        }

        return ResponseEntity.ok(
                "Student Name: " + name + ", Age: " + age);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Invalid input. Please check your request.");
    }
}
