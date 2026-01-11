package com.ai.app.controller;

import com.ai.app.dto.csrf.CSRFToken;
import com.ai.app.dto.login.LoginRequestDto;
import com.ai.app.dto.login.LoginResponseDto;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/csrf")
@AllArgsConstructor
@Slf4j
public class CSRFController {

    @GetMapping("/csrf-token")
    public ResponseEntity<CSRFToken> getCsrfToken(HttpServletRequest request) {

        // Spring Security automatically isko request attribute mein daal deti hai

        CsrfToken token = (CsrfToken) request.getAttribute("_csrf");
        if(token == null){
            return ResponseEntity.ok(new CSRFToken("CSRF Disbaled",null));
        }

        log.info("Token Value: {}" , token.getToken());
        log.info("Header Name: {}" , token.getHeaderName());
        return ResponseEntity.ok(new CSRFToken("CSRF Enabled",token));
    }

    @GetMapping("/set-cookie")
    public String setCookie(HttpServletResponse response) {
        // 1. Create a cookie
        Cookie cookie = new Cookie("SessionID", "XYZ123");

        // 2. Add to response
        response.addCookie(cookie);
        return "Cookie has been set from Java!";
    }

    @GetMapping("/set-cookie-server")
    public String setCookieServer(HttpServletResponse response) {
        // 1. Create a cookie
        Cookie cookie = new Cookie("CookieServer", "Server12345");

        // 2. Set Security Flags
        cookie.setHttpOnly(true);   // JS cannot read this
        cookie.setSecure(true);     // Send only over HTTPS
        cookie.setMaxAge(3600);     // 1 hour expiry

        // 3. Add to response
        response.addCookie(cookie);
        return "Cookie Server has been set from Java!";
    }

    @GetMapping("/set-session")
    public String getDashboard(HttpServletRequest request) {
        // 1. Get the session (creates one if it doesn't exist)
        HttpSession session = request.getSession();

        // 2. Store data in the session (Server-side)
        session.setAttribute("user_role", "admin");
        session.setAttribute("cart_count", 5);

        // 3. Set how long the session stays in memory (in seconds)
        session.setMaxInactiveInterval(1800); // 30 minutes

        return "Data saved in Server Session!";
    }

    @GetMapping("/get-session")
    public Map<String, Object> getUserInfo(HttpServletRequest request) {
        HttpSession session = request.getSession();

        Map<String, Object> data = new HashMap<>();
        data.put("role", session.getAttribute("user_role"));
        data.put("cart", session.getAttribute("cart_count"));

        return data; // This sends JSON to the browser
    }

}
