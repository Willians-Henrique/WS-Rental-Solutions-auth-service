package com.ws_solution.WS_Retail_Solutions_backend.repositories;

import com.ws_solution.WS_Retail_Solutions_backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
    Optional<User> findByCpf(String cpf);
    List<User> findByStatus(String status);
}
