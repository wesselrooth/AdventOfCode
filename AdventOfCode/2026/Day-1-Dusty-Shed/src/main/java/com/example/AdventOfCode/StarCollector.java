package com.example.AdventOfCode;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;

public class StarCollector {

    private InputLoader loader = new InputLoader();

    public long partOne(String input) throws URISyntaxException, IOException {
        List<Long> list = loader.concertInputToListOfLong(input);
        ContainerManager containerManager = new ContainerManager();
        Map<Long, Long> resultMap = containerManager.calculateFrequencyOfNumber(list);
        List<Map.Entry<Long, Long>> sortedMap = containerManager.sortMapBasedOnValueReversed(resultMap);
        return sortedMap.stream()
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a,b)-> a * b);
    }

    public long partTwo(String input) throws URISyntaxException, IOException {
        List<Long> list = loader.concertInputToListOfLong(input);
        ContainerManager containerManager = new ContainerManager();
        Map<Long, Long> resultMap = containerManager.calculateFrequencyOfNumber(list);
        List<Map.Entry<Long, Long>> sortedMap = containerManager.sortMapBasedOnValue(resultMap);
        return sortedMap.stream()
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a,b)-> a * b);
    }

}
