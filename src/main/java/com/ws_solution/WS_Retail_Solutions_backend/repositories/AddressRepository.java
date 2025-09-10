package com.ws_solution.WS_Retail_Solutions_backend.repositories;

import com.ws_solution.WS_Retail_Solutions_backend.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AddressRepository extends JpaRepository<Address, UUID> {
    List<Address> findByUserId(UUID userId);
}
