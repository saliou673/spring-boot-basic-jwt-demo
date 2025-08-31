package com.saliou.jwt_autentication_demo.controller;

import com.saliou.jwt_autentication_demo.bean.JwtToken;
import com.saliou.jwt_autentication_demo.bean.LoginRequest;
import com.saliou.jwt_autentication_demo.service.JwtTokenService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {
    private final JwtTokenService tokenService;

    public AuthenticationController(JwtTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping(value = "/authenticate", consumes = "application/json")
    public ResponseEntity<JwtToken> authenticate(@RequestBody LoginRequest loginForm) {
        String jwtToken = tokenService.createToken(loginForm.email(), loginForm.password());

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth(jwtToken);

        return new ResponseEntity<>(new JwtToken(jwtToken), httpHeaders, HttpStatus.OK);
    }
}
