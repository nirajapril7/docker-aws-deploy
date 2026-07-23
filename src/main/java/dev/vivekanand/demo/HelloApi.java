package dev.vivekanand.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloApi {
    private final String studentId;

    public HelloApi(@Value("${STUDENT_ID:unknown}") String studentId) {
        this.studentId = studentId;
    }

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> hello() {
        return ResponseEntity.ok(
                Map.of(
                        "message", "Hello from Grand Calvin Server !!",
                        "version", "1.0.0",
                        "student", studentId
                )
        );
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}
