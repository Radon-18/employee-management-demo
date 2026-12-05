package com.aphie;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/*@SpringBootTest
class TilasWebManagementApplicationTests {

    @Test
    void contextLoads() {
    }
*/


    /**
     *
     * 生成JWT
     */
    public class JwtTest {

        // 生成 + 解析，一个方法内跑完
        @Test
        public void testGenAndParse() {
            // 随机生成 HS256 密钥，256 bit / 32 字节
            SecretKey key = Jwts.SIG.HS256.key().build();
            System.out.println("密钥(base64): " + Encoders.BASE64.encode(key.getEncoded()));

            Map<String, Object> claims = new HashMap<>();
            claims.put("id", 1);
            claims.put("name", "tom");

            String jwt = Jwts.builder()
                    .signWith(key)
                    .claims(claims)
                    .expiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                    .compact();
            System.out.println("token: " + jwt);

            Claims parsed = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(jwt)
                    .getPayload();
            System.out.println("解析: " + parsed);


        }
    }
//}
