package com.example.Auth.JWT.filter;

import com.example.Auth.JWT.token.JwtAuthenticationToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtValidationFilter extends OncePerRequestFilter {
    private final AuthenticationManager authenticationManager;


    public JwtValidationFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;

    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String token = getToken(request);
       if(token!=null){
           JwtAuthenticationToken authenticationToken = new JwtAuthenticationToken(token);
           Authentication authentication= authenticationManager.authenticate(authenticationToken);
           if(authentication.isAuthenticated()){
               SecurityContextHolder.getContext().setAuthentication(authentication);
           }

       }
        filterChain.doFilter(request, response);
    }

    private String getToken(HttpServletRequest request) {

        String bearerToken= request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        // You can use AntPathMatcher for glob patterns
        AntPathMatcher matcher = new AntPathMatcher();
        return matcher.match("/api/user-register", request.getServletPath()) ||
            matcher.match("/public/**", request.getServletPath());
    }
}
