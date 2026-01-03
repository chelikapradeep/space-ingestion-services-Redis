package com.keylent.space.controller;

import com.keylent.space.service.RequestIngestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/space")
public class SpaceAcceptController {

    private final RequestIngestionService service;

    public SpaceAcceptController(RequestIngestionService service) {
        this.service = service;
    }

    @GetMapping("/accept")
    public ResponseEntity<String> accept(
            @RequestParam String id,
            @RequestParam(required = false) String endpoint) {

        try {
            service.process(id, endpoint);
            return ResponseEntity.ok("ok");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("failed");
        }
    }
}
