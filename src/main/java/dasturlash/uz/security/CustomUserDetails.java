package dasturlash.uz.security;

import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.entity.enums.ProfileRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Wraps a {@link ProfileEntity} so the whole profile (id, name, role, ...) is
 * available directly from the Spring Security context without an extra DB call.
 */
public class CustomUserDetails implements UserDetails {

    private final ProfileEntity profile;

    public CustomUserDetails(ProfileEntity profile) {
        this.profile = profile;
    }

    public ProfileEntity getProfile() {
        return profile;
    }

    public String getId() {
        return profile.getId();
    }

    public ProfileRole getRole() {
        return profile.getRole();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (profile.getRole() == null) {
            return List.of();
        }
        return List.of(new SimpleGrantedAuthority(profile.getRole().name()));
    }

    @Override
    public String getPassword() {
        return profile.getPassword();
    }

    @Override
    public String getUsername() {
        return profile.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
