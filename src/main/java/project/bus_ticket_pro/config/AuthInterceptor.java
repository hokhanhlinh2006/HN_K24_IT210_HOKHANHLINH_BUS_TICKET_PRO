package project.bus_ticket_pro.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return true;   // Nếu chưa đăng nhập để Spring Security xử lý
        }
        // Kiểm tra role của user
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean isStaff = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_STAFF"));
        boolean isPassenger = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_PASSENGER"));

        // Passenger không được vào admin/staff
        if (isPassenger && (uri.startsWith("/admin") || uri.startsWith("/staff"))) {
            response.sendRedirect("/home?accessDenied=true");
            return false;
        }

        // Staff không được vào admin
        if (isStaff && uri.startsWith("/admin")) {
            response.sendRedirect("/staff/tickets?accessDenied=true");
            return false;
        }

        return true;
    }
}
