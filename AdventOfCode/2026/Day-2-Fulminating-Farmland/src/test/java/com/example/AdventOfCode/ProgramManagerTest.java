package com.example.AdventOfCode;

import com.example.AdventOfCode.inputHelper.InputHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ProgramManagerTest {

    @ParameterizedTest
    @MethodSource("provideColorCombinations")
    void calculateDistance(WayPoint start, WayPoint end, long expected) {
        // Arrange
        ProgramManager manager = new ProgramManager(List.of(WayPoint.values()));

        // Act
        long result = manager.calculateDistance(start, end);

        // Assert
        assertEquals(expected, result);
    }

    static Stream<Arguments> provideColorCombinations() {
        return Stream.of(
                Arguments.of(WayPoint.RED, WayPoint.RED, 6),
                Arguments.of(WayPoint.RED, WayPoint.ORANGE, 1),
                Arguments.of(WayPoint.RED, WayPoint.YELLOW, 2),
                Arguments.of(WayPoint.RED, WayPoint.GREEN, 3),
                Arguments.of(WayPoint.RED, WayPoint.BLUE, 4),
                Arguments.of(WayPoint.RED, WayPoint.VIOLET, 5),

                Arguments.of(WayPoint.ORANGE, WayPoint.RED, 5),
                Arguments.of(WayPoint.ORANGE, WayPoint.ORANGE, 6),
                Arguments.of(WayPoint.ORANGE, WayPoint.YELLOW, 1),
                Arguments.of(WayPoint.ORANGE, WayPoint.GREEN, 2),
                Arguments.of(WayPoint.ORANGE, WayPoint.BLUE, 3),
                Arguments.of(WayPoint.ORANGE, WayPoint.VIOLET, 4),

                Arguments.of(WayPoint.YELLOW, WayPoint.RED, 4),
                Arguments.of(WayPoint.YELLOW, WayPoint.ORANGE, 5),
                Arguments.of(WayPoint.YELLOW, WayPoint.YELLOW, 6),
                Arguments.of(WayPoint.YELLOW, WayPoint.GREEN, 1),
                Arguments.of(WayPoint.YELLOW, WayPoint.BLUE, 2),
                Arguments.of(WayPoint.YELLOW, WayPoint.VIOLET, 3),

                Arguments.of(WayPoint.GREEN, WayPoint.RED, 3),
                Arguments.of(WayPoint.GREEN, WayPoint.ORANGE, 4),
                Arguments.of(WayPoint.GREEN, WayPoint.YELLOW, 5),
                Arguments.of(WayPoint.GREEN, WayPoint.GREEN, 6),
                Arguments.of(WayPoint.GREEN, WayPoint.BLUE, 1),
                Arguments.of(WayPoint.GREEN, WayPoint.VIOLET, 2),

                Arguments.of(WayPoint.BLUE, WayPoint.RED, 2),
                Arguments.of(WayPoint.BLUE, WayPoint.ORANGE, 3),
                Arguments.of(WayPoint.BLUE, WayPoint.YELLOW, 4),
                Arguments.of(WayPoint.BLUE, WayPoint.GREEN, 5),
                Arguments.of(WayPoint.BLUE, WayPoint.BLUE, 6),
                Arguments.of(WayPoint.BLUE, WayPoint.VIOLET, 1),

                Arguments.of(WayPoint.VIOLET, WayPoint.RED, 1),
                Arguments.of(WayPoint.VIOLET, WayPoint.ORANGE, 2),
                Arguments.of(WayPoint.VIOLET, WayPoint.YELLOW, 3),
                Arguments.of(WayPoint.VIOLET, WayPoint.GREEN, 4),
                Arguments.of(WayPoint.VIOLET, WayPoint.BLUE, 5),
                Arguments.of(WayPoint.VIOLET, WayPoint.VIOLET, 6)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "ror, rro",
            "rybryb, rrbbyy",
            "rrr, rrr",
            "ooo, ooo",
            "rryybb, rrbbyy",
            "rrrbbb, rrrbbb",
            "yyrroo, rrooyy",
            "vvvvvv, vvvvvv",
            "vrvbvg, rvvvbg"
    })
    void rearrangeListOfWayPoints(String input, String expectedOutput) {
        // Arrange
        List<WayPoint> inputList = InputHelper.convertStringToListOfWayPoints(input);
        List<WayPoint> expected = InputHelper.convertStringToListOfWayPoints(expectedOutput);
        ProgramManager manager = new ProgramManager(List.of(WayPoint.values()));
        List<WayPoint> output = new ArrayList<>();

        // Act
        List<WayPoint> result =  manager.rearrangeWayPointList(WayPoint.RED, output, inputList);

        // Assert
        assertEquals(expected, result);
    }
}