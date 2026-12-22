package com.example.AdventOfCode;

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

    public List<WayPoint> rearrangeWayPointList(List<WayPoint> wayPoints) {
        return null;
    }
}
