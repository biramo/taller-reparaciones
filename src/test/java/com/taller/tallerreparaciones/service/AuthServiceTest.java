package com.taller.tallerreparaciones.service;

import com.taller.tallerreparaciones.dto.LoginRequestDTO;
import com.taller.tallerreparaciones.dto.RegisterRequestDTO;
import com.taller.tallerreparaciones.model.Usuario;
import com.taller.tallerreparaciones.repository.UsuarioRepository;
import com.taller.tallerreparaciones.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UsuarioRepository usuarioRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtService jwtService;
    @Mock private UserDetailsService userDetailsService;

    @InjectMocks
    private AuthService authService;

    @Test
    void noDebePermitirRegistrarUsernameYaExistente() {
        RegisterRequestDTO dto = new RegisterRequestDTO();
        dto.setUsername("admin");
        dto.setPassword("123456");

        when(usuarioRepository.findByUsername("admin"))
                .thenReturn(Optional.of(new Usuario()));

        assertThrows(IllegalArgumentException.class, () -> authService.register(dto));

        // Verifica que, al fallar antes, NUNCA se llegó a guardar nada
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void debeGenerarTokenAlRegistrarUsuarioNuevo() {
        RegisterRequestDTO dto = new RegisterRequestDTO();
        dto.setUsername("nuevo");
        dto.setPassword("123456");

        when(usuarioRepository.findByUsername("nuevo")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("123456")).thenReturn("hash-falso");

        User userDetails = new User("nuevo", "hash-falso", Collections.emptyList());
        when(userDetailsService.loadUserByUsername("nuevo")).thenReturn(userDetails);
        when(jwtService.generarToken(userDetails)).thenReturn("token-falso-123");

        var resultado = authService.register(dto);

        assertEquals("token-falso-123", resultado.getToken());
        verify(usuarioRepository).save(any(Usuario.class));
    }
}