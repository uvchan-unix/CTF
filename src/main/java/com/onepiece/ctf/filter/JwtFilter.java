package com.onepiece.ctf.filter;

import com.onepiece.ctf.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;


@Component
public class JwtFilter extends OncePerRequestFilter {

    private static final String COOKIE_NAME = "token";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = extractBearerToken(request)
                .or(() -> extractTokenFromCookie(request))
                .orElse(null);

        Claims claims = null;

        if (token != null) {
            claims = JwtUtil.parseToken(token).orElse(null);
        }

        if (claims == null) {
            String newToken = JwtUtil.createToken("public");

            Cookie cookie = new Cookie(COOKIE_NAME, newToken);
            cookie.setPath("/");
            cookie.setHttpOnly(false);
            cookie.setMaxAge(60 * 60);
            response.addCookie(cookie);

            claims = JwtUtil.parseToken(newToken).orElse(null);
        }

        boolean isMarine = JwtUtil.isMarine(claims);
        request.setAttribute("jwtClaims", claims);
        request.setAttribute("isMarine", isMarine);

        filterChain.doFilter(request, response);
    }

    private Optional<String> extractBearerToken(HttpServletRequest request) {
        String auth = request.getHeader("Authorization");
        if (auth != null && auth.toLowerCase().startsWith("bearer ")) {
            return Optional.of(auth.substring(7).trim());
        }
        return Optional.empty();
    }

    private Optional<String> extractTokenFromCookie(HttpServletRequest request) {
        if (request.getCookies() == null) return Optional.empty();
        return Arrays.stream(request.getCookies())
                .filter(c -> COOKIE_NAME.equals(c.getName()))
                .map(Cookie::getValue)
                .findFirst();
    }
}
