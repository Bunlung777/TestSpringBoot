package com.Napat.temp.interceptor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import com.Napat.temp.utils.JwTUtils;

import io.micrometer.common.lang.NonNull;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor{

private final JwTUtils jwTUtils;
public AuthInterceptor(JwTUtils jwTUtils) {
    this.jwTUtils = jwTUtils;
}
@Override
public boolean preHandle(@NonNull HttpServletRequest request, HttpServletResponse response, Object handler)
throws Exception {
    String authHeader = request.getHeader("Authorization");
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Missing or invalid Authorization header");
    }
    String token = authHeader.substring(7);
    if (!jwTUtils.isTokenValid(token) || jwTUtils.isTokenExpired(token)) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid or expired token");
    }
    String email = jwTUtils.getEmailFromToken(token);
    if (email == null) {
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Missing or invalid Authorization email");

    }
    request.setAttribute("email", email);
    return true;
}

}
