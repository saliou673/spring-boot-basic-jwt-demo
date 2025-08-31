package com.saliou.jwt_autentication_demo.service;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.stream.Collectors;

import static com.saliou.jwt_autentication_demo.config.JwtConfiguration.DEFAULT_JWT_ALGORITHM;

/**
 * Service for managing JSON Web Token (JWT) creation and authentication in a Spring Security context.
 * This class provides functionality to generate and encode JWT tokens for authenticated users.
 */
@Service
public class JwtTokenService {
    private final JwtEncoder jwtEncoder;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;

    public JwtTokenService(JwtEncoder jwtEncoder, AuthenticationManagerBuilder authenticationManagerBuilder) {
        this.jwtEncoder = jwtEncoder;
        this.authenticationManagerBuilder = authenticationManagerBuilder;
    }

    public String createToken(String email, String password) {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(email, password);

        Authentication authentication = authenticateUser(authenticationToken);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return createToken(authentication);
    }

    private Authentication authenticateUser(UsernamePasswordAuthenticationToken authenticationToken) {
        try {
            return authenticationManagerBuilder.getObject().authenticate(authenticationToken);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String createToken(Authentication authentication) {
        String authorities = authentication.getAuthorities()
                .stream().map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(" "));

        JwtClaimsSet claims = buildClaims(authentication, authorities);

        JwsHeader jwsHeader = JwsHeader.with(DEFAULT_JWT_ALGORITHM).build();
        return this.jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();
    }

    private JwtClaimsSet buildClaims(Authentication authentication, String authorities) {
        Instant now = Instant.now();

        return JwtClaimsSet.builder()
                .issuedAt(now)
                .expiresAt(now.plusSeconds(60*30)) // 30 Minutes
                .subject(authentication.getName())
                .claim("auth", authorities)
                .build();
    }
}
