package com.kiady.grokone;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    @GetMapping({"/hello", "/hello/{name}"})
    public Map<String, String> hello(@PathVariable(name = "name", required = false) String name) {
        Map<String, String> response = new HashMap<>();
        response.put("message", String.format("Hello %s", name != null ? name : "World"));
        response.put("timestamp", getCurrentTimestamp());
        return response;
    }

    @GetMapping({"/greet", "/greet/{name}"})
    public ResponseEntity<Map<String, String>> greet(@PathVariable(name = "name", required = false) String name) {
        Map<String, String> response = new HashMap<>();
        String timestamp = getCurrentTimestamp();
        if (name == null || name.trim().isEmpty()) {
            response.put("error", "Le nom est requis");
            response.put("timestamp", timestamp);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else {
            response.put("greeting", String.format("Bienvenue %s!", name));
            response.put("timestamp", timestamp);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        Map<String, String> response = new HashMap<>();
        response.put("appName", "GrokOne API");
        response.put("version", "1.0");
        response.put("timestamp", getCurrentTimestamp());
        return response;
    }

    @GetMapping("/example")
    public ResponseEntity<String> example() {
        return new ResponseEntity<>("Tout va bien !", HttpStatus.OK);
    }

    @GetMapping("/hello/{name}/uppercase")
    public ResponseEntity<Map<String, String>> uppercase(@PathVariable String name) {
        Map<String, String> response = new HashMap<>();
        String timestamp = getCurrentTimestamp();
        if (name == null || name.trim().isEmpty()) {
            response.put("error", "Le nom est requis");
            response.put("timestamp", timestamp);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        response.put("message", String.format("Bonjour %s", name.toUpperCase()));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}