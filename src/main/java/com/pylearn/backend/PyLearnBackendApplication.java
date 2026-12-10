package com.pylearn.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.context.WebServerApplicationContext;

@SpringBootApplication
public class PyLearnBackendApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(PyLearnBackendApplication.class, args);
        if (!(context instanceof WebServerApplicationContext webContext)) {
            return;
        }
        int port = webContext.getWebServer().getPort();
        System.out.println("\n==================================================================");
        System.out.println("  PyLearn Spring Boot Backend running on http://127.0.0.1:" + port);
        System.out.println("  WebSocket Endpoint : ws://127.0.0.1:" + port + "/ws");
        System.out.println("  REST API Endpoint  : http://127.0.0.1:" + port + "/api");
        System.out.println("==================================================================\n");
    }
}
