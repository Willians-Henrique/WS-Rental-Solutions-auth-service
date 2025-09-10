package com.ws_solution.WS_Retail_Solutions_backend.services;

import com.ws_solution.WS_Retail_Solutions_backend.entities.User;
import com.ws_solution.WS_Retail_Solutions_backend.repositories.RoleRepository;
import com.ws_solution.WS_Retail_Solutions_backend.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public List<User> allUsers() {
        return userRepository.findAll();
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o e-mail: " + email));
    }

}
