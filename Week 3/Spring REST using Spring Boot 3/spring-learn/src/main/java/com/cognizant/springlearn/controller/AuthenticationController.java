package com.cognizant.springlearn.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Hands-on 10: Authentication Controller that generates JWT tokens.
 *
 * JWT Process:
 *   1. Client sends username and password (Basic Auth) to /authenticate
 *   2. Server validates credentials, creates JWT token, and responds it back
 *   3. Client attaches the token in subsequent requests as "Bearer TOKEN"
 *   4. Server validates the token (JWT) on each client request
 *
 * Test using:
 *   curl -s -u user:pwd http://localhost:8080/authenticate
 *
 * Expected Response:
 *   {"token":"eyJhbGciOiJIUzI1NiJ9..."}
 *
 * Note: Uses jjwt 0.12.x API (compatible with Java 17 / Spring Boot 3).
 *       The original exercise uses jjwt 0.9.0 which requires javax.xml.bind
 *       (removed in Java 11+). The logic remains identical.
 */
@RestController
public class AuthenticationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationController.class);

    /**
     * Shared secret key for signing and verifying JWTs.
     * Must be at least 256 bits (32 bytes) for HS256.
     * IMPORTANT: In production, store this in a secure vault, not in source code.
     */
    static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(
            "my-super-secret-key-for-jwt-auth-32b!".getBytes(StandardCharsets.UTF_8));

    /**
     * Authenticates the user via Basic Auth and returns a JWT token.
     *
     * Spring automatically reads the "Authorization" header value and passes it
     * as the authHeader parameter via @RequestHeader.
     *
     * The Authorization header for Basic Auth has the format:
     *   "Basic Base64(username:password)"
     *
     * @param authHeader The Authorization header value (e.g., "Basic dXNlcjpwd2Q=")
     * @return A map containing the generated JWT token.
     */
    @GetMapping("/authenticate")
    public Map<String, String> authenticate(@RequestHeader("Authorization") String authHeader) {
        LOGGER.info("Start of authenticate()");
        LOGGER.debug("Authorization Header: {}", authHeader);

        // Step 1: Decode the Basic Auth header to extract the username
        String user = getUser(authHeader);

        // Step 2: Generate a JWT token for the authenticated user
        String token = generateJwt(user);

        // Step 3: Return the token in a map (Spring converts to JSON)
        Map<String, String> map = new HashMap<>();
        map.put("token", token);

        LOGGER.info("End of authenticate()");
        return map;
    }

    /**
     * Reads the Authorization header and decodes the Base64-encoded credentials
     * to extract the username.
     *
     * Header format: "Basic Base64(username:password)"
     * Example: "Basic dXNlcjpwd2Q=" → decode → "user:pwd" → extract "user"
     *
     * @param authHeader The raw Authorization header value.
     * @return The extracted username.
     */
    private String getUser(String authHeader) {
        LOGGER.info("Start of getUser()");

        // Get the Base64-encoded text after "Basic "
        String encodedCredentials = authHeader.substring("Basic ".length());
        LOGGER.debug("Encoded credentials: {}", encodedCredentials);

        // Decode using Java 8+ Base64 decoder
        byte[] decodedBytes = Base64.getDecoder().decode(encodedCredentials);
        String decodedString = new String(decodedBytes, StandardCharsets.UTF_8);
        LOGGER.debug("Decoded credentials: {}", decodedString);

        // Extract the username (text before the colon)
        String user = decodedString.substring(0, decodedString.indexOf(":"));
        LOGGER.debug("User: {}", user);

        LOGGER.info("End of getUser()");
        return user;
    }

    /**
     * Generates a JWT token for the given user.
     *
     * Token contains:
     *   - subject: the username
     *   - issuedAt: current timestamp
     *   - expiration: 20 minutes from now (1,200,000 ms)
     *   - signature: HS256 with the shared secret key
     *
     * jjwt 0.12.x API (Spring Boot 3 compatible):
     *   - .subject()    replaces .setSubject()
     *   - .issuedAt()   replaces .setIssuedAt()
     *   - .expiration() replaces .setExpiration()
     *   - .signWith()   takes a SecretKey object instead of a raw string
     *
     * @param user The username to encode in the token.
     * @return The compact JWT string.
     */
    private String generateJwt(String user) {
        LOGGER.info("Start of generateJwt()");

        String token = Jwts.builder()
                .subject(user)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1200000)) // 20 minutes
                .signWith(SECRET_KEY)
                .compact();

        LOGGER.debug("Generated token: {}", token);
        LOGGER.info("End of generateJwt()");
        return token;
    }
}
