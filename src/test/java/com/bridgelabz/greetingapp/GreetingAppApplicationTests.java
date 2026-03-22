package com.bridgelabz.greetingapp;

/*
 * GreetingAppApplicationTests.java
 *
 * Basic Spring Boot context load test for the Greeting Application.
 * Verifies that the Spring application context starts without any
 * configuration errors before running the application.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GreetingAppApplicationTests {

    // Verifies that the Spring application context loads successfully without errors
    @Test
    void contextLoads() {
    }
}
