package com.ws_solution.WS_Retail_Solutions_backend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class RegisterUserDto {

    private String name;
    private String cpf;
    private String rg;
    private String issuingAuthority;
    private String rgIssuingState;
    private String email;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String password;
    private String maritalStatus;
    private String nationality;
    private String avatar;
    private String status;
    private Boolean mustChangePassword;
    private String createdBy;
    private UUID roleId;
}
