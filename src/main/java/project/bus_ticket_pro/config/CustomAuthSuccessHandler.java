package project.bus_ticket_pro.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        String redirectUrl = "/home";

        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
             //Nếu là STAFF thì chuyển tới trang quản lý vé
            if ("ROLE_ADMIN".equals(role)) {
                redirectUrl = "/admin/bus";
                break;
            } else if ("ROLE_STAFF".equals(role)) {
                redirectUrl = "/staff/tickets";
                break;
            }
        }

        response.sendRedirect(request.getContextPath() + redirectUrl);
    }
}
