package com.ir.filter;

import com.ir.client.UserServiceClient;
import com.ir.model.auth.Token;
import feign.FeignException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomBearerTokenAuthenticationFilter extends OncePerRequestFilter {

    private final UserServiceClient userServiceClient;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        log.debug("CustomBearerTokenAuthenticationFilter: Request received for URI: {}", request.getRequestURI());

        final String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (Token.isBearerToken(authorizationHeader)) {
            final String jwt = Token.getJwt(authorizationHeader);

            try {
                userServiceClient.validateToken(jwt);
                log.debug("Token validation succeeded for request: {}", request.getRequestURI());

                final UsernamePasswordAuthenticationToken authentication = userServiceClient.getAuthentication(jwt);

                SecurityContextHolder.getContext().setAuthentication(authentication);

            } catch (FeignException e) {
                log.error("Token validation failed for request: {}", request.getRequestURI(), e);

                if (e instanceof FeignException.Unauthorized || e instanceof FeignException.Forbidden) {
                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                } else {
                    response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
                }
                response.getWriter().write(e.getMessage());
            }
        } else {
            log.warn("Missing or invalid Authorization header for request: {}", request.getRequestURI());
        }

        filterChain.doFilter(request, response);
    }


}
