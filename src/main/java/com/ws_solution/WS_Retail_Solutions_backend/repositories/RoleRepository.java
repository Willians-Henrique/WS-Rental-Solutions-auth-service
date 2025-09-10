package com.ws_solution.WS_Retail_Solutions_backend.repositories;

import com.ws_solution.WS_Retail_Solutions_backend.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {

}
