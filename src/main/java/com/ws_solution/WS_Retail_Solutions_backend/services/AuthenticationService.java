package com.ws_solution.WS_Retail_Solutions_backend.services;

import com.ws_solution.WS_Retail_Solutions_backend.dto.LoginUserDto;
import com.ws_solution.WS_Retail_Solutions_backend.dto.RegisterUserDto;
import com.ws_solution.WS_Retail_Solutions_backend.entities.Role;
import com.ws_solution.WS_Retail_Solutions_backend.entities.User;
import com.ws_solution.WS_Retail_Solutions_backend.repositories.RoleRepository;
import com.ws_solution.WS_Retail_Solutions_backend.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public User signup(RegisterUserDto registerUserDto) {
        Role role = roleRepository.findById(registerUserDto.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role não encontrada"));

        User user = User.builder()
                .name(registerUserDto.getName())
                .cpf(registerUserDto.getCpf())
                .rg(registerUserDto.getRg())
                .issuingAuthority(registerUserDto.getIssuingAuthority())
                .rgIssuingState(registerUserDto.getRgIssuingState())
                .email(registerUserDto.getEmail())
                .password(passwordEncoder.encode(registerUserDto.getPassword()))
                .maritalStatus(registerUserDto.getMaritalStatus())
                .nationality(registerUserDto.getNationality())
                .avatar(registerUserDto.getAvatar())
                .status(registerUserDto.getStatus() != null ? registerUserDto.getStatus() : "active")
                .mustChangePassword(registerUserDto.getMustChangePassword() != null ? registerUserDto.getMustChangePassword() : true)
                .createdBy(registerUserDto.getCreatedBy() != null ? registerUserDto.getCreatedBy() : "SYSTEM")
                .role(role)
                .build();
    return userRepository.save(user);
    }

    public User authenticate(LoginUserDto loginUserDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginUserDto.getEmail(), loginUserDto.getPassword())
        );
        return userRepository.findByEmail(loginUserDto.getEmail()).orElseThrow();
    }

}
