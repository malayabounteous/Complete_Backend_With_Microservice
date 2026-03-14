package com.microservice.auth.jwtutil;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtility {
    private final String SECRET="malayasahumalayasahumalayasahumalayasahumalayasahu2004";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username,String role)
    {
        return Jwts.builder().setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*10))
                .claim("role",role)
                .signWith(key,SignatureAlgorithm.HS256)
                .compact();
    }

    public String extracrRole(String token)
    {
        return (String) Jwts.parser().setSigningKey(key).parseClaimsJws(token)
                .getBody().get("role");
    }

    public String extractUsername(String token) {
        return Jwts.parser().setSigningKey(key).parseClaimsJws(token)
                .getBody().getSubject();
    }
    public boolean validateToken(String token)
    {
        try {
             Jwts.parserBuilder().setSigningKey(key)
                    .build().parseClaimsJws(token);
            return true;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }
}
