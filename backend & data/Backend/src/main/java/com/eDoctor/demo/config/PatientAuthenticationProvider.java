package com.eDoctor.demo.config;

import com.auth0.jwt.algorithms.Algorithm;
import com.eDoctor.demo.dtos.PatientDto;
import com.eDoctor.demo.services.PatientService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import com.auth0.jwt.JWT;
import org.springframework.security.core.Authentication;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;




import java.util.Base64;
import java.util.Collections;
import java.util.Date;

@RequiredArgsConstructor
@Component
public class PatientAuthenticationProvider {
    @Value("${security.jwt.token.secret-key:secret-key}")
    private String secretKey;

    private final PatientService patientService;

    @PostConstruct
    protected void init() {
        // this is to avoid having the raw secret key available in the JVM
        secretKey = Base64.getEncoder().encodeToString(secretKey.getBytes());
    }

    public String createToken(PatientDto patientDto) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + 3600000); // 1 hour

        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        return JWT.create()
                .withSubject(patientDto.getEmail())
                .withIssuedAt(now)
                .withExpiresAt(validity)
                .withClaim("firstName", patientDto.getPrenom())
                .withClaim("lastName", patientDto.getNom())
                .withClaim("role", patientDto.getRole())
                .sign(algorithm);
    }



    public Authentication validateToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        JWTVerifier verifier = JWT.require(algorithm)
                .build();

        DecodedJWT decoded = verifier.verify(token);
        String role = decoded.getClaim("role").asString();

        GrantedAuthority authority = new SimpleGrantedAuthority(role);

        PatientDto patientDto = PatientDto.builder()
                .email(decoded.getSubject())
                .prenom(decoded.getClaim("firstName").asString())
                .nom(decoded.getClaim("lastName").asString())
                .build();

        return new UsernamePasswordAuthenticationToken(patientDto, null, Collections.singletonList(authority));
    }
}
