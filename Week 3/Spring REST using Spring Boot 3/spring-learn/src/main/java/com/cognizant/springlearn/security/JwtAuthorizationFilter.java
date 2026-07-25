package com.cognizant.springlearn.security;

import com.cognizant.springlearn.controller.AuthenticationController;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Hands-on 10: JWT Authorization Filter.
 *
 * This filter intercepts ALL incoming requests and checks for a valid JWT
 * Bearer token in the Authorization header. It extends BasicAuthenticationFilter
 * so that Basic Auth still works for the /authenticate endpoint.
 *
 * Flow:
 *   1. Check if the Authorization header starts with "Bearer "
 *   2. If not, pass through to the next filter (Basic Auth may handle it)
 *   3. If yes, parse and validate the JWT token
 *   4. If valid, set the authentication in SecurityContext (user is authenticated)
 *   5. If invalid, return null (request is rejected as Unauthorized)
 *
 * Note: Spring Boot 3 uses jakarta.servlet (not javax.servlet).
 *       jjwt 0.12.x uses .verifyWith() and .parseSignedClaims() instead of
 *       the old .setSigningKey() and .parseClaimsJws().
 */
public class JwtAuthorizationFilter extends BasicAuthenticationFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtAuthorizationFilter.class);

    public JwtAuthorizationFilter(AuthenticationManager authenticationManager) {
        super(authenticationManager);
        LOGGER.info("Start");
        LOGGER.debug("{}: ", authenticationManager);
    }

    /**
     * Intercepts each request to check for JWT Bearer token.
     * If a valid Bearer token is found, sets the authentication in the SecurityContext.
     * If no Bearer token is present, passes through to the next filter.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res,
                                    FilterChain chain) throws IOException, ServletException {
        LOGGER.info("Start");
        String header = req.getHeader("Authorization");
        LOGGER.debug("Authorization header: {}", header);

        // If no Bearer token, pass through (Basic Auth may handle it)
        if (header == null || !header.startsWith("Bearer ")) {
            chain.doFilter(req, res);
            return;
        }

        // Validate the JWT and set authentication
        UsernamePasswordAuthenticationToken authentication = getAuthentication(req);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        chain.doFilter(req, res);
        LOGGER.info("End");
    }

    /**
     * Parses the JWT token from the Authorization header and extracts the user.
     *
     * jjwt 0.12.x API changes from 0.9.0:
     *   - Jwts.parser()         → Jwts.parser() (returns JwtParserBuilder)
     *   - .setSigningKey(str)   → .verifyWith(SecretKey)
     *   - .parseClaimsJws(str)  → .parseSignedClaims(str)
     *   - jws.getBody()         → jws.getPayload()
     *
     * @param request The HTTP request containing the Authorization header.
     * @return Authentication token if JWT is valid, null otherwise.
     */
    private UsernamePasswordAuthenticationToken getAuthentication(HttpServletRequest request) {
        String token = request.getHeader("Authorization");

        if (token != null) {
            try {
                // Parse and validate the JWT using the shared secret key
                Jws<Claims> jws = Jwts.parser()
                        .verifyWith(AuthenticationController.SECRET_KEY)
                        .build()
                        .parseSignedClaims(token.replace("Bearer ", ""));

                String user = jws.getPayload().getSubject();
                LOGGER.debug("JWT validated for user: {}", user);

                if (user != null) {
                    return new UsernamePasswordAuthenticationToken(user, null, new ArrayList<>());
                }
            } catch (JwtException ex) {
                LOGGER.error("JWT validation failed: {}", ex.getMessage());
                return null;
            }
        }
        return null;
    }
}
