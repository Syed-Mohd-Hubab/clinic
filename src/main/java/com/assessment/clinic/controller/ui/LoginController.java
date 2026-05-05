package com.assessment.clinic.controller.ui;

import com.assessment.clinic.dto.LoginRequest;
import com.assessment.clinic.dto.LoginResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Controller
public class LoginController {
    @Autowired private RestTemplate restTemplate;

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @PostMapping("/login")
    public String login(LoginRequest loginRequest, HttpServletResponse response, Model model) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<LoginRequest> entity = new HttpEntity<>(loginRequest, headers);
            ResponseEntity<LoginResponse> responseEntity = restTemplate.postForEntity(
                    "http://localhost:8080/api/auth/login", entity, LoginResponse.class);
            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                // Forward the cookie from the REST response to the browser
                for (String cookieHeader : responseEntity.getHeaders().get("Set-Cookie")) {
                    response.addHeader("Set-Cookie", cookieHeader);
                }
                return "redirect:/home";
            } else {
                model.addAttribute("error", "Login failed");
                return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Invalid credentials or server error");
            return "login";
        }
    }

    @GetMapping("/home")
    public String home() { return "home"; }

    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("JWT", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        response.setHeader("Set-Cookie", "JWT=; Max-Age=0; Expires=Thu, 01 Jan 1970 00:00:00 GMT; Path=/; HttpOnly");

        return "redirect:/login";
    }
}
