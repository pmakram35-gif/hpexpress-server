package com.hpexpress.server.repository;

import com.hpexpress.server.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {
}