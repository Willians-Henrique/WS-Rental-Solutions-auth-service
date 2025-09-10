package com.ws_solution.WS_Retail_Solutions_backend.repositories;

import com.ws_solution.WS_Retail_Solutions_backend.entities.Phone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PhoneRepository extends JpaRepository<Phone, UUID> {
    List<Phone> findByUserId(UUID userId);
}
