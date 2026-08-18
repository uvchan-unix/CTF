package com.onepiece.ctf.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Optional;

public class JwtUtil {


    private static final String SECRET = "Sivaji_vaila_jalebi_is_the_ultimate_key";
    private static final Key HMAC_KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    private static final long VALIDITY_MS = 1000L * 60 * 60;


    public static String createToken(String user) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .setSubject(user)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + VALIDITY_MS))
                .signWith(HMAC_KEY, SignatureAlgorithm.HS256)
                .setHeaderParam("typ","JWT")
                .compact();
    }

    /**
     * Parse and validate a token. Returns claims if valid, otherwise empty.
     */
    public static Optional<Claims> parseToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(HMAC_KEY)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return Optional.of(claims);
        } catch (JwtException | IllegalArgumentException ex) {
            return Optional.empty();
        }
    }

    public static boolean isMarine(Claims claims) {
        if (claims == null) return false;
        String sub = claims.getSubject();
        return "Harlow".equalsIgnoreCase(sub);
    }
}
