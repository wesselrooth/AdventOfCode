package com.example.AdventOfCode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

class StarCollectorTest {

    @ParameterizedTest
    @CsvSource({
            "test-input,186276",
            "puzzle-input,134626765",
    })
    void partOne(String filename,long expected) throws URISyntaxException, IOException {
        // Arrange
        StarCollector starCollector = new StarCollector();
        // Act
        long result = starCollector.partOne(filename);
        // Asset
        assertEquals(expected,result);
    }

    @ParameterizedTest
    @CsvSource({
            "test-input,193050",
            "puzzle-input,220355787",
    })
    void partTwo(String filename,long expected) throws URISyntaxException, IOException {
        // Arrange
        StarCollector starCollector = new StarCollector();
        // Act
        long result = starCollector.partTwo(filename);
        // Asset
        assertEquals(expected,result);
    }
}