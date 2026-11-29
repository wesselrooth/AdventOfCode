package com.example.AdventOfCode;

import java.util.ArrayList;
import java.util.List;

public class ElligableFilter {

    public static List<Rectangle> removeRectangleWhichContainsRedTiles(List<Rectangle> input, List<RedTile> redTileList) {
        List<Rectangle> result = new ArrayList<Rectangle>();

        for(Rectangle rectangle : input) {
            if (rectangle.containsRedTile(redTileList)) {
                continue;
            }
            result.add(rectangle);

        }
        return  result;
    }

    public static List<Rectangle> removeRectangleWherePointsAreNotOnAGreenTileLine(List<Rectangle> input, List<RedTile> pointList) {
        List<Rectangle> result = new ArrayList<Rectangle>();

        for(Rectangle rectangle : input) {
            if (!rectangle.pointIsOnGreenTileLine(rectangle.getLeftTop(), pointList)){
                continue;
            }
            result.add(rectangle);
        }

        return result;
    }

}
