package com.jvls.spring_security_demo.security;

import com.jvls.spring_security_demo.Dto.authLoginDto;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class jwtUtils {

    private final String SECRET_KEY_STRING = "YCmQv2m8TTO0ldbqVjRIe2CXP1G0GVDP";
    private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());

    public String generateToken(UserDetails userDetails){
        return Jwts.builder().subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 ))
                .signWith(SECRET_KEY,Jwts.SIG.HS256)
                .compact();
    }

    public boolean validateToken(String token, UserDetails username){
        System.out.println(getTokenDetails(token));
        return getTokenDetails(token).equals(username.getUsername());
    }

    public String getTokenDetails(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
