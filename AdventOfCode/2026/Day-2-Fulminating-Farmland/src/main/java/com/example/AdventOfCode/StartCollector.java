package com.example.AdventOfCode;

import com.example.AdventOfCode.inputHelper.InputHelper;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public class StartCollector {

    public long partOne(String fileName) throws IOException, URISyntaxException {
        List<WayPoint> wayPoints = InputHelper.convertFileToWayPoints(fileName);
        ProgramManager manager =  new ProgramManager(List.of(WayPoint.values()));
        return manager.runProgram(wayPoints);

    }

}
