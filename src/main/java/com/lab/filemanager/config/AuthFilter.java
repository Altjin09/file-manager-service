package com.lab.filemanager.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.lab.filemanager.client.SoapAuthClient;
import com.lab.filemanager.model.ValidateResult;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthFilter extends OncePerRequestFilter {

    @Autowired
    private SoapAuthClient soapAuthClient;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(401);
            response.getWriter().write("Missing Authorization");
            return;
        }

        String token = authHeader.substring(7);
        ValidateResult result = soapAuthClient.validateToken(token);

        if (!result.isValid()) {
            response.setStatus(401);
            response.getWriter().write("Invalid token");
            return;
        }

        request.setAttribute("userId", result.getUserId());
        request.setAttribute("username", result.getUsername());

        filterChain.doFilter(request, response);
    }
}