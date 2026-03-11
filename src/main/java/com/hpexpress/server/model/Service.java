package com.hpexpress.server.model;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private String serviceImage;
    private String description;

    // Constructors
    public Service() {}

    public Service(String serviceName, String serviceImage, String description) {
        this.serviceName = serviceName;
        this.serviceImage = serviceImage;
        this.description = description;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public String getServiceImage() { return serviceImage; }
    public void setServiceImage(String serviceImage) { this.serviceImage = serviceImage; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}