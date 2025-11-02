package com.samjsn.samjsn.service;

import com.samjsn.samjsn.model.Gebruiker;
import com.samjsn.samjsn.repository.GebruikerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    private final GebruikerRepository gebruikerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(GebruikerRepository gebruikerRepository, PasswordEncoder passwordEncoder) {
        this.gebruikerRepository = gebruikerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Gebruiker registerGebruiker(String gebruikersnaam, String wachtwoord, String email, String rol) {
        if (gebruikerRepository.existsByGebruikersnaam(gebruikersnaam)) {
            throw new RuntimeException("Gebruikersnaam is al in gebruik");
        }

        if (gebruikerRepository.existsByEmail(email)) {
            throw new RuntimeException("Email is al in gebruik");
        }

        Gebruiker gebruiker = new Gebruiker();
        gebruiker.setGebruikersnaam(gebruikersnaam);
        gebruiker.setWachtwoord(passwordEncoder.encode(wachtwoord));
        gebruiker.setEmail(email);

        Set<String> rollen = new HashSet<>();
        rollen.add(rol);
        gebruiker.setRollen(rollen);

        return gebruikerRepository.save(gebruiker);
    }

    public Gebruiker findByGebruikersnaam(String gebruikersnaam) {
        return gebruikerRepository.findByGebruikersnaam(gebruikersnaam)
                .orElseThrow(() -> new RuntimeException("Gebruiker niet gevonden"));
    }
}