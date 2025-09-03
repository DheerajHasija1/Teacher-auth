package com.techerAuth.teacher_auth_api.config;

import org.springframework.stereotype.Component;

@Component
public class JwtConstant {
    public static final String SECRET_KEY = "2b44b0b00fd822d8ce753e54dac3d468b53194dbccdbe23d7baa5ef5fbc414ca4b";
    public static final String JWT_HEADER = "Authorization";
}
