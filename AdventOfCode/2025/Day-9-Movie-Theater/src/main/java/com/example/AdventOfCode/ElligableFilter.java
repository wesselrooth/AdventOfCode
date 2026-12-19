package com.example.AdventOfCode;

import java.util.List;

public class ElligableFilter {

    public static List<Rectangle> setElligableWhenAllCornerPointsAreOnAGreenTileLine(List<Rectangle> input, List<RedTile> pointList) {
        for(Rectangle rectangle : input) {
            if (rectangle.isElligable()) {
                continue;
            }

            if(rectangle.isInsidePolygon(pointList)) {
                rectangle.setElligable(true);
            }
        }
        return input;
    }
}
