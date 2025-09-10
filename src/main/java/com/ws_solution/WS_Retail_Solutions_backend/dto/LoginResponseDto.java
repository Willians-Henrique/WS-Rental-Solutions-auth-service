package com.ws_solution.WS_Retail_Solutions_backend.dto;


import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class LoginResponseDto {

    private UUID uuid;
    private String username;
    private String token;
    private long expiresIn;


}
