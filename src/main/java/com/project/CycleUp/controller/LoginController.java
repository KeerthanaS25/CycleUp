package com.project.CycleUp.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // your login.html
    }

    @GetMapping("/postLogin")
    public void redirectAfterLogin(Authentication authentication, HttpServletResponse response) throws IOException {
        if (authentication == null) {
            response.sendRedirect("/login");
            return;
        }

        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
            if (role.equals("ROLE_ADMIN")) {
                response.sendRedirect("/admin/dashboard");
                return;
            } else if (role.equals("ROLE_AGENT")) {
                response.sendRedirect("/agent-dashboard?agentId=1");
                return;
            } else if (role.equals("ROLE_USER")) {
                response.sendRedirect("/user-dashboard");
                return;
            }
        }

        response.sendRedirect("/login");
    }
}
