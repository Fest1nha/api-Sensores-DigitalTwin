package com.sprint1.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * Filtro JWT que intercepta todas as requisições HTTP para validar a presença
 * e a validade de um token JWT no cabeçalho Authorization.
 */
@Component
public class JwtTokenFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtTokenFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Extrai o cabeçalho Authorization
        final String authorizationHeader = request.getHeader("Authorization");
        String jwt = null;
        String subject = null;

        // 2. Verifica se o cabeçalho existe e tem o formato "Bearer <token>"
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            jwt = authorizationHeader.substring(7); // Extrai o token após "Bearer "
            try {
                // 3. Extrai o subject (username) do token
                subject = jwtService.extractSubject(jwt);
            } catch (Exception e) {
                // O token é inválido, expirado ou malformado. O 'subject' permanecerá null.
                System.err.println("JWT Parse Error: " + e.getMessage());
            }
        }

        // 4. Se o subject foi encontrado e NINGUÉM está autenticado no contexto de segurança
        if (subject != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // 5. Valida o token (checa expiração e integridade da assinatura - no JwtService)
            if (jwtService.isTokenValid(jwt)) {
                
                // --- Autenticação Simples ---
                // No contexto deste projeto, estamos assumindo que, se o token é válido,
                // o usuário está autenticado. Não há busca em banco de dados para credenciais.

                // Cria um objeto de autenticação com o subject (username)
                // Collections.emptyList() significa que o usuário não tem papéis/autoridades específicas neste exemplo.
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        subject, // Principal (username)
                        null,    // Credentials (senha - nula após a autenticação com token)
                        Collections.emptyList() // Authorities/Roles
                );
                
                // Adiciona detalhes da requisição à autenticação
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // Define o objeto de autenticação no contexto do Spring Security
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 6. Continua a cadeia de filtros (processa a requisição)
        filterChain.doFilter(request, response);
    }
}
