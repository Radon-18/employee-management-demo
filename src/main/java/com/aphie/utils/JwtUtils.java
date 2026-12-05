package com.aphie.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 随机密钥，44 字符 = 44 字节 → HS256
    // 教程的 "itheima" 只有 7 字节，0.12.x 会直接抛 WeakKeyException
    private static final String signKey = "rhVyErk/Rg75aO4J8piYBon/nmQhRE+xL76O/j9e0Yc=";

    // 由字符串派生 SecretKey，类加载时算一次
    private static final SecretKey KEY =
            Keys.hmacShaKeyFor(signKey.getBytes(StandardCharsets.UTF_8));

    private static final Long expire = 43200000L;   // 12 小时

    /**
     * 生成JWT令牌
     * @param claims JWT第二部分负载 payload 中存储的内容
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + expire))
                .signWith(KEY)
                .compact();
    }

    /**
     * 解析JWT令牌
     * @param jwt JWT令牌
     */
    public static Claims parseJWT(String jwt) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }
}
