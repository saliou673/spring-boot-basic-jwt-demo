package com.saliou.jwt_autentication_demo.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Set;


/**
 * Implementation of the {@link UserDetailsService} interface, providing a method to load user-specific data.
 * This class is designed to return user details in a domain-specific manner.
 *
 * The method {@code loadUserByUsername} retrieves a user by their username and provides
 * the {@link UserDetails} object containing user's information, such as credentials, roles, and account status.
 *
 * Users returned by this service are hardcoded for demonstration or testing purposes.
 * This specific implementation returns a user with the username "user" if found, including a fixed password and authority.
 */
@Component
public class DomainUserDetailService implements UserDetailsService {
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("user".equals(username)) {
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_USER");
                return new User("user", "{noop}password", true, true, true, true, Set.of(authority));
        }
        return null;
    }
}
