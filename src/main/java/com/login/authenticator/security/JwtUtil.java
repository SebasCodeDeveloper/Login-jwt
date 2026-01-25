package com.login.authenticator.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;


/**
 * Utilidad para la gestión de JSON Web Tokens (JWT).
 * Ofrece métodos para la creación, extracción de datos y validación de tokens
 * utilizando el algoritmo de cifrado HS512.
 * * @author SebasCodeDev
 */
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    /**
     * Genera una llave de firma segura a partir del secreto configurado.
     *
     * @return Key compatible con algoritmos HMAC-SHA.
     */
    private Key getSigningKey() {
        byte[] keyBytes = this.jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Crea un token JWT para un usuario autenticado.
     *
     * @param username Identificador principal del usuario (email).
     * @return String que contiene el JWT compacto.
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(getSigningKey(), SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * Extrae el 'subject' (email) contenido en el cuerpo del token.
     *
     * @param token JWT enviado por el cliente.
     * @return El email del usuario.
     */
    public String getEmailFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * Valida la integridad y vigencia del token.
     *
     * @param token JWT a verificar.
     * @return true si el token es válido y no ha expirado; false en caso contrario.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // El token puede estar mal formado, expirado o la firma ser inválida
            return false;
        }
    }
}