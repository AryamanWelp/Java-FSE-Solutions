package com.cognizant.springlearn.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Hands-on 7: Hello World RESTful Web Service.
 *
 * GET /hello → returns "Hello World!!"
 *
 * Test using:
 *   Browser:  http://localhost:8080/hello
 *   Postman:  GET http://localhost:8080/hello
 *   curl:     curl http://localhost:8080/hello
 *
 * Note: The /hello endpoint is configured as permitAll() in SecurityConfig,
 * so no authentication is required.
 */
@RestController
public class HelloController {

    private static final Logger LOGGER = LoggerFactory.getLogger(HelloController.class);

    @GetMapping("/hello")
    public String sayHello() {
        LOGGER.info("Start of sayHello()");

        String response = "Hello World!!";

        LOGGER.info("End of sayHello()");
        return response;
    }
}
