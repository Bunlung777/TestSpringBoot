package com.Napat.temp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.Napat.temp.dtos.DtoLogin;
import com.Napat.temp.dtos.LoginResponseDto;
import com.Napat.temp.dtos.RegisterDto;
import com.Napat.temp.dtos.UserResponseDto;
import com.Napat.temp.models.UserModel;
import com.Napat.temp.repositories.UserRepository;
import com.Napat.temp.utils.JwTUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwTUtils jwtUtil;
    AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwTUtils jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;

    }

    @PostMapping("/register")
    public String register (@Valid @RequestBody RegisterDto registerDto){
        UserModel user = new UserModel(registerDto.getName(), registerDto.getEmail(),
            passwordEncoder.encode(registerDto.getPassword())
        );
        userRepository.save(user);  
        return "Registration Successful";
    }
    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody DtoLogin LoginDto){
        UserModel user = userRepository.findByEmail(LoginDto.getEmail())
        .orElseThrow(()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Email or Password"));
        if(!passwordEncoder.matches(LoginDto.getPassword(), user.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Email or Password");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new LoginResponseDto(
            token,
            user.getName(),
            user.getEmail(),
            "Login Successful"
        );
    }
    //GET Profile
    @GetMapping("/profile")
    public UserResponseDto profile(HttpServletRequest request) {
        String email = (String) request.getAttribute("email"); // ดึง email จาก JWT Interceptor
        Long id = 1L; // ตัวอย่าง สมมุติค่าทดสอบ
        return new UserResponseDto(id, "User from token", email, "Profile loaded successfully");
    }

    
}
