package com.example.jobtrackerapi.controller;

import com.example.jobtrackerapi.dto.LoginRequest;
import com.example.jobtrackerapi.dto.RegisterRequest;
import com.example.jobtrackerapi.model.UserModel;
import com.example.jobtrackerapi.security.JwtUtil;
import com.example.jobtrackerapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest loginRequest) {
        System.out.println("Login API HIT");
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        UserModel user = userService.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (passwordEncoder.matches(password, user.getPassword())) {
            String token = jwtUtil.generateToken(username);
            return Map.of("token", token);
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }

    @PostMapping("/register")
    public String register (@Valid @RequestBody RegisterRequest registerRequest){
        UserModel user = new UserModel();
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(registerRequest.getPassword());

        userService.createAccount(user);
        return "User registered successfully";
    }
}
