package com.example.AdventOfCode.inputHelper;

import com.example.AdventOfCode.WayPoint;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class InputHelper {

    public static List<WayPoint> convertFileToWayPoints(String filePath) throws IOException, URISyntaxException {

        Path inputFile = Paths.get(
                InputHelper.class.getClassLoader().getResource(filePath).toURI()
        );


        List<String> lines = Files.readAllLines(inputFile);

        List<WayPoint> resultList = new ArrayList<>();

        for (String line : lines) {

            resultList.addAll(convertStringToListOfWayPoints(line));
        }
        return resultList;
    }

    public static List<WayPoint> convertStringToListOfWayPoints(String program){
        String[] icons = program.split("");

        List<WayPoint> resultList = new ArrayList<>();
        for (String icon: icons) {
            WayPoint wayPoint = WayPoint.fromChar(icon.charAt(0));
            resultList.add(wayPoint);
        }
        return  resultList;
    }

}
