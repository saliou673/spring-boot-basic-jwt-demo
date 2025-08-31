package com.saliou.jwt_autentication_demo.bean;

/**
 * Represents a request for user login containing email and password credentials.
 * @param email    the user email
 * @param password the user password
 */
public record LoginRequest (String email, String password) {
}
