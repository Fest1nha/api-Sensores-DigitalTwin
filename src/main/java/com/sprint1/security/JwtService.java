package com.sprint1.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Serviço responsável por gerar, extrair e validar Tokens JWT.
 * Utiliza a chave secreta e o tempo de expiração do application.yml.
 */
@Service
public class JwtService {

    // Injeta a chave secreta do application.yml
    @Value("${jwt.secret}")
    private String secretKey;

    // Injeta o tempo de expiração do application.yml
    @Value("${jwt.expiration}")
    private long expirationTime; // Tempo em milissegundos

    /**
     * Gera um token JWT para um determinado assunto (subject).
     * Neste projeto simples, o 'subject' será o nome de usuário (ex: 'admin').
     * @param subject O identificador principal do usuário (subject claim).
     * @return O token JWT gerado.
     */
    public String generateToken(String subject) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, subject);
    }

    /**
     * Cria o token com base nas 'claims' (cargas úteis) e no 'subject'.
     */
    private String createToken(Map<String, Object> claims, String subject) {
        // Converte a chave secreta (String) para um objeto SecretKey
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis())) // Data de emissão
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime)) // Data de expiração
                .signWith(key) // Assina o token com a chave secreta
                .compact();
    }
    
    // --- Métodos de Extração e Validação do Token ---
    
    /**
     * Extrai o 'subject' (username) do token.
     */
    public String extractSubject(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extrai um claim específico do token.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Extrai todas as claims do token de forma segura (verifica a assinatura).
     */
    private Claims extractAllClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        return Jwts.parserBuilder()
                .setSigningKey(key) // Usa a chave secreta para verificar a assinatura
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Verifica se o token expirou.
     */
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Extrai a data de expiração do token.
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Valida se o token é válido para o subject fornecido e se não expirou.
     * Neste exemplo simples, apenas verifica se o token não está expirado.
     * Em uma implementação completa, você verificaria o subject e a validade do usuário.
     * @param token O token a ser validado.
     * @return true se o token for válido e não estiver expirado.
     */
    public Boolean isTokenValid(String token) {
        try {
            return !isTokenExpired(token);
        } catch (Exception e) {
            // Log de erro (e.g., SignatureException, MalformedJwtException)
            System.err.println("Token validation error: " + e.getMessage());
            return false;
        }
    }
}
