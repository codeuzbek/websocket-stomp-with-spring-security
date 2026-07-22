package dasturlash.uz.controller;

import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.util.SpringSecurityUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Spring Security ni test qilish uchun yozilgan api-lar
 */

@RestController
public class DemoController {


    /**
     * Public — no token required (matched by /public/** permitAll).
     */
    @GetMapping("/public/hello")
    public Map<String, String> publicHello() {
        return Map.of("message", "Hello, this endpoint is public");
    }

    /**
     * Authenticated — returns the current profile pulled from the security context.
     */
    @GetMapping("/api/me")
    public ProfileEntity me() {
        return SpringSecurityUtil.getCurrentProfile();
    }

    /**
     * Admin only — requires ROLE_ADMIN (matched by /api/admin/** hasRole("ADMIN")).
     */
    @GetMapping("/api/admin/hello")
    public Map<String, String> adminOnly() {
        return Map.of(
                "message", "Hello admin, you have ROLE_ADMIN",
                "username", SpringSecurityUtil.getCurrentUser().getUsername()
        );
    }
}
