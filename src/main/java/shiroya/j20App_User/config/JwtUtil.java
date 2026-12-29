package shiroya.j20App_User.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil
{
    private final String jwtSecret;

    public JwtUtil(@Value("${jwt.secret}") String jwtSecret)
    {
        this.jwtSecret = jwtSecret;
    }

    private SecretKey getSigningKey()
    {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String userId, List<String> role)
    {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + 60 * 60 * 1000L);

        return Jwts.builder()
                .setSubject(userId)
                .claim("roles", role)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
}
