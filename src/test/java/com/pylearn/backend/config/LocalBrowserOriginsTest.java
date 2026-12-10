package com.pylearn.backend.config;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LocalBrowserOriginsTest {
    @Test
    void acceptsLocalPreviewPortsOnly() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of(LocalBrowserOrigins.patterns()));
        for (String allowed : List.of("http://127.0.0.1:5174", "http://localhost:5173", "http://127.0.0.1:5188")) {
            assertEquals(allowed, config.checkOrigin(allowed));
        }
        for (String other : List.of("https://example.invalid", "http://192.0.2.2:5174", "null")) {
            assertNull(config.checkOrigin(other));
        }
    }
}
