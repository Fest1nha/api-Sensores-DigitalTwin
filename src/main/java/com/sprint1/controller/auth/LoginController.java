package com.sprint1.controller.auth;

import com.sprint1.dto.LoginRequest;
import com.sprint1.dto.LoginResponse;
import com.sprint1.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller responsável por receber as requisições de login e gerar o JWT.
 * O endpoint é /api/auth/login.
 */
@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    // Injeção de dependências via construtor
    public LoginController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    /**
     * Recebe as credenciais do React Native, autentica e retorna um JWT.
     * @param request DTO contendo username e password.
     * @return Token JWT em caso de sucesso.
     */
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest request) {
        try {
            // 1. Tenta autenticar o usuário usando o AuthenticationManager
            // (que usará o UserDetailsService configurado - próximo passo!)
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            // 2. Se a autenticação for bem-sucedida, gera o token JWT
            String jwt = jwtService.generateToken(authentication.getName());

            // 3. Retorna o token na resposta
            return ResponseEntity.ok(new LoginResponse(jwt));

        } catch (AuthenticationException e) {
            // Se a autenticação falhar (usuário/senha inválidos)
            System.err.println("Falha na autenticação para o usuário: " + request.getUsername());
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
    }
}
