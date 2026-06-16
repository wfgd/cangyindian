package com.example.cangyindian.config;

import com.example.cangyindian.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        
        if (token == null || token.isEmpty()) {
            response.setStatus(401);
            response.getWriter().write("{\"code\": 401, \"message\": \"未登录\"}");
            return false;
        }
        
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        
        Integer role = jwtUtil.getRoleFromToken(token);
        if (role == null) {
            response.setStatus(401);
            response.getWriter().write("{\"code\": 401, \"message\": \"token无效\"}");
            return false;
        }
        
        String requestUri = request.getRequestURI();
        if (requestUri.startsWith("/api/admin/") && role != 1) {
            response.setStatus(403);
            response.getWriter().write("{\"code\": 403, \"message\": \"权限不足\"}");
            return false;
        }
        
        return true;
    }
}