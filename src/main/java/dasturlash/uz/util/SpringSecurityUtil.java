package dasturlash.uz.util;

import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.entity.enums.ProfileRole;
import dasturlash.uz.security.CustomUserDetails;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


public final class SpringSecurityUtil {

    public static Authentication getAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }
        return authentication;
    }


    public static CustomUserDetails getCurrentUser() {
        Authentication authentication = getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetails details) {
            return details;
        }
        return null;
    }

    public static ProfileEntity getCurrentProfile() {
        CustomUserDetails user = getCurrentUser();
        return user == null ? null : user.getProfile();
    }

}
