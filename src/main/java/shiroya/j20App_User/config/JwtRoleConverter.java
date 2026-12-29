package shiroya.j20App_User.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
public class JwtRoleConverter
        implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {

        List<String> roles = jwt.getClaimAsStringList("roles");

        if (roles == null) {
            return List.of();
        }

        return roles.stream()
                .<GrantedAuthority>map(role -> {

                    if ("ROLE_ADMIN".equals(role)) {
                        return new SimpleGrantedAuthority("ROLE_ADMIN");
                    }

                    if ("ROLE_USER".equals(role)) {
                        return new SimpleGrantedAuthority("ROLE_USER");
                    }

                    return new SimpleGrantedAuthority(role);
                })
                .toList();
    }
}