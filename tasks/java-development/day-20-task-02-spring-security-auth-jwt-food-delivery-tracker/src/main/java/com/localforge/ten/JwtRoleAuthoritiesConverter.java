package com.localforge.ten;

import java.util.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

public final class JwtRoleAuthoritiesConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    @Override public Collection<GrantedAuthority> convert(Jwt jwt) {
        List<String> roles = jwt.getClaimAsStringList("roles");
        if (roles == null) return List.of();
        return roles.stream().filter(role -> role != null && role.matches("[A-Z][A-Z0-9_]*"))
            .map(role -> (GrantedAuthority) new SimpleGrantedAuthority("ROLE_" + role)).distinct().toList();
    }
}
