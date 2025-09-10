package com.ws_solution.WS_Retail_Solutions_backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UserListResponseDto {
    private UUID id;
    private String name;
    private String cpf;
    private String rg;
    private String issuingAuthority;
    private String rgIssuingState;
    private String email;
    private String maritalStatus;
    private String nationality;
    private String avatar;
    private String status;
    private Boolean mustChangePassword;
    private LocalDateTime createdAt;
    private String createdBy;
    private String roleName;
}
