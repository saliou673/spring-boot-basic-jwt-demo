package com.saliou.jwt_autentication_demo.bean;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a JWT (JSON Web Token) used for authentication and authorization purposes.
 * Serialization:
 * The @JsonProperty annotation maps the "id_token" JSON property to this record's idToken field.
 */
public record JwtToken (@JsonProperty("id_token")String idToken) {
}
