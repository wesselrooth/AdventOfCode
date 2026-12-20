package com.example.AdventOfCode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

class StartCollectorTest {

    @ParameterizedTest
    @CsvSource({
            "test-input-1,11",
            "test-input-2,30",
            "test-input-3,35",
            "puzzle-input,3341"
    })
    void partOne(String fileName, long expected) throws IOException, URISyntaxException {
        // Arrange
        StartCollector collector = new StartCollector();
        // Act
        long result = collector.partOne(fileName);

        // Assert
        assertEquals(expected, result);
    }
}