package com.ws_solution.WS_Retail_Solutions_backend.controllers;

import com.ws_solution.WS_Retail_Solutions_backend.dto.UserListResponseDto;
import com.ws_solution.WS_Retail_Solutions_backend.entities.User;
import com.ws_solution.WS_Retail_Solutions_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserListResponseDto> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();

        UserListResponseDto currentUserDto = UserListResponseDto.builder()
                .id(currentUser.getId())
                .name(currentUser.getName())
                .cpf(currentUser.getCpf())
                .rg(currentUser.getRg())
                .issuingAuthority(currentUser.getIssuingAuthority())
                .rgIssuingState(currentUser.getRgIssuingState())
                .email(currentUser.getEmail())
                .maritalStatus(currentUser.getMaritalStatus())
                .nationality(currentUser.getNationality())
                .avatar(currentUser.getAvatar())
                .status(currentUser.getStatus())
                .mustChangePassword(currentUser.getMustChangePassword())
                .createdAt(currentUser.getCreatedAt())
                .createdBy(currentUser.getCreatedBy())
                .roleName(currentUser.getRole() != null ? currentUser.getRole().getNameRole() : null)
                .build();

        return ResponseEntity.ok(currentUserDto);
    }

    @GetMapping
    public ResponseEntity<List<UserListResponseDto>> allUsers() {
        List<User> users = userService.allUsers();
        List<UserListResponseDto> userDtos = users.stream().map(user -> UserListResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .cpf(user.getCpf())
                .rg(user.getRg())
                .issuingAuthority(user.getIssuingAuthority())
                .rgIssuingState(user.getRgIssuingState())
                .email(user.getEmail())
                .maritalStatus(user.getMaritalStatus())
                .nationality(user.getNationality())
                .avatar(user.getAvatar())
                .status(user.getStatus())
                .mustChangePassword(user.getMustChangePassword())
                .createdAt(user.getCreatedAt())
                .createdBy(user.getCreatedBy())
                .roleName(user.getRole() != null ? user.getRole().getNameRole() : null)
                .build()
        ).toList();
        return ResponseEntity.ok(userDtos);
    }

}
