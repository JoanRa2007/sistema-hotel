package com.hotel.seguridad.controller;

import com.hotel.seguridad.entity.Usuario;
import com.hotel.seguridad.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwsHeader; // <-- IMPORTANTE
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm; // <-- IMPORTANTE
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UsuarioRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    public AuthController(UsuarioRepository userRepo, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        userRepo.save(usuario);
        return ResponseEntity.ok(Map.of("mensaje", "Usuario registrado con éxito"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario loginReq) {
        Usuario usuario = userRepo.findByUsername(loginReq.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(loginReq.getPassword(), usuario.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "Contraseña incorrecta"));
        }

        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plusSeconds(3600))
                .subject(usuario.getUsername())
                .claim("roles", usuario.getRol())
                .build();

        // FIX DEFINITIVO: Forzar el uso del algoritmo HS256 compatible con nuestro SecretKey
        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();

        return ResponseEntity.ok(Map.of("token", token));
    }

    @DeleteMapping("/limpiar-base-de-datos-tmp")
    public ResponseEntity<?> limpiar() {
        userRepo.deleteAll();
        return ResponseEntity.ok(Map.of("mensaje", "Tabla usuarios vaciada con éxito"));
    }
}