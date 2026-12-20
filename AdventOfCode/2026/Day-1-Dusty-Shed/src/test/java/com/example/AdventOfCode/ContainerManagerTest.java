package com.example.AdventOfCode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ContainerManagerTest {

    @Test
    void constructorTest() {
        // Arrange + Act + Assert
        assertDoesNotThrow(ContainerManager::new);
    }

    @ParameterizedTest
    @CsvSource({
            "112,1,2",
            "112,2,1",
            "1111,1,4",
            "12345,3,1",
            "987898,8,3",
            "555123,5,3",
            "0000,0,4",
            "112233,1,2",
            "112233,2,2",
            "112233,3,2"
    })
    void calculateFrequencyTest(String input, long key, long expected) {
        // Arrange
        List<Long> list = Arrays.stream(input.split(""))
                .map(Long::valueOf)
                .toList();

        ContainerManager sut = new ContainerManager();

        // Act
        Map<Long, Long> result = sut.calculateFrequencyOfNumber(list);

        // Assert
        assertEquals(expected, result.get(key));
    }

}