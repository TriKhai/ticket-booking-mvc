package com.foxbae.ticketbookingmvc.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
class LoggingIntegrationTest {
    
    
    private static final Logger log = LoggerFactory.getLogger(LoggingIntegrationTest.class);

    @Test
    void sayHello() {
        // Arrange
        int a = 5;
        int b = 6;

        // Act
        int result = a + b;


        // Assert
        assertEquals(11, result);
    }

    @Test
    void shouldWriteInfoLogToFile() throws Exception {
        // Arrange
        String message = "LOGGING_TEST_" + UUID.randomUUID();

        Path logFile = Path.of("logs/test/ticketbooking-test.log");

        // Act
        log.info("{}", message);

        // Assert
        assertTrue(Files.exists(logFile), "Log file should exist");

        String content = Files.readString(logFile);

        assertTrue(
                content.contains(message),
                "Log file should contain the test message"
        );
    }   

}