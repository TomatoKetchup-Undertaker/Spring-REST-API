package com.localforge.ten;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
    @GetMapping("/api/public") public Map<String, String> publicEndpoint() { return Map.of("access", "public"); }
    @GetMapping("/api/user/profile") public Map<String, String> userEndpoint() { return Map.of("access", "user"); }
    @GetMapping("/api/admin/reports") public Map<String, String> adminEndpoint() { return Map.of("access", "admin"); }
}
