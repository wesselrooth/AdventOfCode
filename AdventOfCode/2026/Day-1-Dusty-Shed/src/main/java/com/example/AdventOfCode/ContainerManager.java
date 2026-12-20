package com.example.AdventOfCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContainerManager {


    public ContainerManager() {

    }

    public Map<Long, Long> calculateFrequencyOfNumber(List<Long> input) {
        Map<Long, Long> result = new HashMap<>();
        for (Long id : input) {
            if(result.containsKey(id)) {
                result.put(id, result.get(id) + 1);
            } else {
                result.put(id, 1L);
            }
        }
        return result;
    }

    public List<Map.Entry<Long, Long>> sortMapBasedOnValueReversed(Map<Long, Long> input ) {
        List<Map.Entry<Long, Long>> list = new ArrayList<>(input.entrySet());
        list.sort(Map.Entry.comparingByValue());
        return list.reversed();
    }

    public List<Map.Entry<Long, Long>> sortMapBasedOnValue(Map<Long, Long> input ) {
        List<Map.Entry<Long, Long>> list = new ArrayList<>(input.entrySet());
        list.sort(Map.Entry.comparingByValue());
        return list;
    }

}
