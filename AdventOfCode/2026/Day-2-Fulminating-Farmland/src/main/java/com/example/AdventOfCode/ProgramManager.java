package com.example.AdventOfCode;

import java.util.ArrayList;
import java.util.List;

public class ProgramManager {

    private final List<WayPoint> wayPoints;

    public ProgramManager(List<WayPoint> wayPoints) {
        this.wayPoints = wayPoints;
    }

    public long calculateDistance(WayPoint start, WayPoint end) {

        if (start.equals(end)) {
            return wayPoints.size();
        }

        long startIndex = wayPoints.indexOf(start);
        long endIndex = wayPoints.indexOf(end);

        return (endIndex - startIndex + wayPoints.size()) % wayPoints.size();
    }

    public long runProgram(List<WayPoint> wayPoints) {

        WayPoint start = WayPoint.RED;
        long totalDistance = 0;
        for (WayPoint wayPoint : wayPoints) {
            long distance = calculateDistance(start, wayPoint);
            totalDistance += distance;
            start = wayPoint;
        }

        return totalDistance;
    }

    public List<WayPoint> rearrangeWayPointList(WayPoint start, List<WayPoint> reArrangedOutput, List<WayPoint> program) {

        WayPoint highest = null;
        long highestDistance = 0;

        for (WayPoint wayPoint : program) {
            long distance = calculateDistance(start, wayPoint);

            if (highest == null) {
                highest = wayPoint;
                highestDistance = distance;
                continue;
            }

            if (distance > highestDistance) {
                highestDistance = distance;
                highest = wayPoint;
            }
        }

        reArrangedOutput = rearrangeList(highest, reArrangedOutput,program);
        WayPoint newStart = reArrangedOutput.getLast();
        if(program.stream().anyMatch(x -> !x.equals(newStart))) {
            reArrangedOutput =  rearrangeWayPointList(newStart, reArrangedOutput,program);
        } else {
            reArrangedOutput.addAll(program);
        }
        return reArrangedOutput;
    }
    private List<WayPoint> rearrangeList(WayPoint highest, List<WayPoint> output, List<WayPoint> program) {
        program.stream().filter(x -> x.name().equals(highest.name())).forEach(output::add);
        program.removeIf(x -> x.name().equals(highest.name()));
        return output;
    }

}
