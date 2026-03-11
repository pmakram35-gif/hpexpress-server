package com.hpexpress.server.controller;

import com.hpexpress.server.model.Service;
import com.hpexpress.server.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {

    private final ServiceRepository repository;

    // Constructor injection
    public ServiceController(ServiceRepository repository) {
        this.repository = repository;
    }

    // GET all services
    @GetMapping
    public List<Service> getServices() {
        return repository.findAll();
    }
}