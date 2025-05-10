package iuh.fit.se.util;

import org.springframework.security.oauth2.jwt.Jwt;

public class JwtConverter {
	public static String extractRealmIdFromJwt(Jwt jwt) {
        String issuer = jwt.getClaimAsString("iss");
        if (issuer == null) {
            throw new IllegalStateException("Issuer claim is missing in JWT");
        }
        // Giả sử issuer có dạng http://<host>/realms/<realmId>
        String[] parts = issuer.split("/");
        return parts[parts.length - 1]; // Lấy phần cuối cùng là realmName
    }
}	
