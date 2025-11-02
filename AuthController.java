package com.samjsn.samjsn.controller;

import com.samjsn.samjsn.dto.JwtResponse;
import com.samjsn.samjsn.dto.LoginRequest;
import com.samjsn.samjsn.dto.RegisterRequest;
import com.samjsn.samjsn.security.JwtUtil;
import com.samjsn.samjsn.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerGebruiker(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            authService.registerGebruiker(
                    registerRequest.getGebruikersnaam(),
                    registerRequest.getWachtwoord(),
                    registerRequest.getEmail(),
                    registerRequest.getRol()
            );
            return ResponseEntity.ok("Gebruiker succesvol geregistreerd");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginGebruiker(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getGebruikersnaam(),
                            loginRequest.getWachtwoord()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);

            return ResponseEntity.ok(new JwtResponse(token, userDetails.getUsername()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ongeldige gebruikersnaam of wachtwoord");
        }
    }
}