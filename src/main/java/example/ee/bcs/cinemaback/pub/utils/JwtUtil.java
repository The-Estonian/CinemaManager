package example.ee.bcs.cinemaback.pub.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Optional;

@SuppressWarnings("java:S6437")
public class JwtUtil {
    private JwtUtil() {
        // static class
    }
    private static final String SECRET_KEY = "xEy9cMveCxsU7QfjwQ1c6BpCtqCymSB0nj0bwX2zw6VzqV4wGTpty48r6+vNxJSd1JrR0M9ERoYEres3bk3OmA==";
    private static final long EXPIRATION_TIME = 86400000; // 1 day in milliseconds
    public static String generateToken(String username) {
        SecretKey key = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8),
                SignatureAlgorithm.HS512.getJcaName());
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .signWith(key)
            .compact();
    }
    public static Optional<String> extractUsername(String token) {
        SecretKey key = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8),
                SignatureAlgorithm.HS512.getJcaName());
        return Optional.ofNullable(Jwts.parserBuilder()
            .setSigningKey(key)
                .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject());
    }
    public static boolean validateToken(String token, String username) {
        String extractedUsername = extractUsername(token).orElseThrow(
                () -> new SecurityException("Invalid token")
        );
        return extractedUsername.equals(username) && !isTokenExpired(token);
    }
    private static boolean isTokenExpired(String token) {

        SecretKey key = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8),
                SignatureAlgorithm.HS512.getJcaName());
        Date expiration = Jwts.parserBuilder()
            .setSigningKey(key)
                .build()
            .parseClaimsJws(token)
            .getBody()
            .getExpiration();
        return expiration.before(new Date());
    }
}
