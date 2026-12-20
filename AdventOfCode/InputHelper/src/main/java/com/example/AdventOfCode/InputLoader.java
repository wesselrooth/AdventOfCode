package com.example.AdventOfCode;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class InputLoader {

    public List<Long> concertInputToListOfLong(String filename) throws URISyntaxException, IOException {

        Path inputFile = Paths.get(
                InputLoader.class.getClassLoader().getResource(filename).toURI()
        );

        List<Long> resultList = new ArrayList<>();

        List<String> lines = Files.readAllLines(inputFile);

        for (String line : lines) {
            resultList.add(Long.parseLong(line));
        }

        return resultList;
    }


}
