package com.nearlone.page_planner.common.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // 生成安全的签名密钥
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成 JWT Token
     * @param userId 用户ID
     * @return Token 字符串
     */
    public String generateToken(Long userId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .subject(userId.toString()) // 将 userId 作为主体载荷存入 token
                .issuedAt(now) // 签发时间
                .expiration(expiryDate) // 过期时间
                .signWith(getSigningKey()) // 使用密钥和 HS256 算法签名
                .compact();
    }

    /**
     * 解析并验证 JWT Token
     * @param token 前端传来的 Token
     * @return 解析成功返回 userId，失败或过期返回 null
     */
    public Long getUserIdFromToken(String token) {
        try {
            // 解析 Token，如果被篡改或已过期，这里会抛出 JwtException 异常
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            return Long.parseLong(claims.getSubject());
        } catch (JwtException | IllegalArgumentException e) {
            // 解析失败（过期、签名错误、格式错误等）
            return null;
        }
    }
}