package com.ws_solution.WS_Retail_Solutions_backend.controllers;

import com.ws_solution.WS_Retail_Solutions_backend.dto.LoginResponseDto;
import com.ws_solution.WS_Retail_Solutions_backend.dto.LoginUserDto;
import com.ws_solution.WS_Retail_Solutions_backend.dto.RegisterUserDto;
import com.ws_solution.WS_Retail_Solutions_backend.entities.User;
import com.ws_solution.WS_Retail_Solutions_backend.security.JwtService;
import com.ws_solution.WS_Retail_Solutions_backend.services.AuthenticationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final JwtService jwtService;


    @PostMapping("/signup")
    public ResponseEntity<RegisterUserDto> register(@RequestBody RegisterUserDto registerUserDto) {

        User registeredUser = authenticationService.signup(registerUserDto);
        RegisterUserDto userDto = RegisterUserDto.builder()
                .email(registeredUser.getEmail())
                .name(registeredUser.getName())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginUserDto loginUserDto) {


        User authenticatedUser = authenticationService.authenticate(loginUserDto);
        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponseDto loginResponse = LoginResponseDto.builder()
                .uuid(authenticatedUser.getId())
                .username(authenticatedUser.getUsername())
                .token(jwtToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(loginResponse);
    }


}

