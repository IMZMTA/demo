package com.ai.app.dto.csrf;

import org.springframework.security.web.csrf.CsrfToken;

public record CSRFToken(String message, CsrfToken token) {
}
