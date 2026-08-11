package com.lovable.lovable;

import com.lovable.lovable.dto.Auth.JwtInfo;
import com.lovable.lovable.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@RequiredArgsConstructor
@Component
public class AuthUtils {
    @Value("${jwt.secretKey}")
    private  String secretKey;

    private SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    public String generateJwtToken(JwtInfo jwtInfo){
        return Jwts.builder()
                .claims(Map.of(
                        "userId", jwtInfo.userId()
                ))
                .subject(jwtInfo.email())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5))
                .signWith(getSignKey())
                .compact();
    }

    public JwtInfo parseJwtToken (String token){
        Claims claims=Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return new JwtInfo(claims.getSubject(), Long.parseLong(claims.get("userId").toString()));
    }


    public static User getUserFromSecurityUserContext (){
        return ((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal());
    }


}
