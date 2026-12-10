package com.pylearn.backend.config;

/** Browser frontends supported by the local preview; this is not Python isolation. */
final class LocalBrowserOrigins {
    private LocalBrowserOrigins() {}

    static String[] patterns() {
        return new String[]{"http://127.0.0.1:[*]", "http://localhost:[*]"};
    }
}
