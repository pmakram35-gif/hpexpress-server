package com.hpexpress.server.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", 500);
        resp.put("message", ex.getMessage());
        resp.put("timestamp", Instant.now().toString());
        return ResponseEntity.status(500).body(resp);
    }
}