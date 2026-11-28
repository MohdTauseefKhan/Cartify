package in.mtk.cartify.service;

import in.mtk.cartify.entity.CustomUserDetails;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JWTService {

    @Value("${jwt.secret}")
    private String key;

    @Value("${jwt.expiry}")
    private Long expiry;

    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(key)
        );
    }

    public String generateToken(UserDetails userDetails) {
        Date now = new Date();
        return Jwts
                .builder()
                .signWith(getSigningKey())
                .expiration(new Date(now.getTime()+expiry))
                .issuedAt(now)
                .subject(userDetails.getUsername())
                .compact();

    }

    public boolean validateToken(String token, CustomUserDetails customUserDetails){
        String email = extractEmail(token);

        return email.equals(customUserDetails.getUsername());
    }

    public String extractEmail(String token) {
        return Jwts
                .parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
