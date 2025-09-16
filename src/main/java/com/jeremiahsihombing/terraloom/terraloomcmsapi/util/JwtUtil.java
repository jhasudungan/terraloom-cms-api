package com.jeremiahsihombing.terraloom.terraloomcmsapi.util;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.security.CMSAccessToken;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Instant;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    // Generate token
    public CMSAccessToken generateToken(UserDetails userDetails) {

        // 24 hours
        long EXPIRATION_MS = 1000 * 60 * 60 * 24;
        Instant now = Instant.now();
        Instant expiry = now.plusMillis(EXPIRATION_MS);

        String token = Jwts.builder()
                .setSubject(userDetails.getUsername())
                .claim("roles", userDetails.getAuthorities())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();

        CMSAccessToken cmsAccessToken = new CMSAccessToken();
        cmsAccessToken.setToken(token);
        cmsAccessToken.setExpiredAt(expiry);

        return cmsAccessToken;

    }

    // Get key as bytes
    private Key getSignKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // validate token
    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    // get claims from token
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // extract username from token
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // Check if token expired
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

}
