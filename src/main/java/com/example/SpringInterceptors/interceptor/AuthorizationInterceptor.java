package com.example.SpringInterceptors.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String userRole = request.getHeader("x-user-role");

        if (userRole != null && !userRole.equals("ADMIN")) {
            //for authorization
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);

            response.setContentType("text/plain");
            response.getWriter().write("Not Authorized");

            return false;
        }

        return true;
    }
}
