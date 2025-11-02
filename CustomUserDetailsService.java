package com.samjsn.samjsn.security;

import com.samjsn.samjsn.model.Gebruiker;
import com.samjsn.samjsn.repository.GebruikerRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final GebruikerRepository gebruikerRepository;

    public CustomUserDetailsService(GebruikerRepository gebruikerRepository) {
        this.gebruikerRepository = gebruikerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String gebruikersnaam) throws UsernameNotFoundException {
        Gebruiker gebruiker = gebruikerRepository.findByGebruikersnaam(gebruikersnaam)
                .orElseThrow(() -> new UsernameNotFoundException("Gebruiker niet gevonden: " + gebruikersnaam));

        return new User(
                gebruiker.getGebruikersnaam(),
                gebruiker.getWachtwoord(),
                mapRolesToAuthorities(gebruiker.getRollen())
        );
    }

    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<String> rollen) {
        return rollen.stream()
                .map(rol -> new SimpleGrantedAuthority("ROLE_" + rol))
                .collect(Collectors.toList());
    }
}