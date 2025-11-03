package com.example.authservice.service;

import com.example.authservice.dto.AuthResponseDTO;
import com.example.authservice.dto.LoginRequestDTO;
import com.example.authservice.dto.UserRequestDTO;

public interface AuthService {

    AuthResponseDTO register(UserRequestDTO userRequestDTO);

    AuthResponseDTO login(LoginRequestDTO loginRequestDTO);

}
