package com.localforge.ten;

import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;
import static org.junit.jupiter.api.Assertions.*;

class JwtRoleAuthoritiesConverterTest {
    @Test void mapsOnlyWellFormedRolesToSpringAuthorities() {
        Jwt jwt = Jwt.withTokenValue("test-token").header("alg", "HS256")
            .issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(60))
            .claim("roles", List.of("USER", "ADMIN", "bad-role")).build();
        var authorities = new JwtRoleAuthoritiesConverter().convert(jwt);
        assertEquals(List.of("ROLE_USER", "ROLE_ADMIN"), authorities.stream().map(Object::toString).toList());
    }
}
