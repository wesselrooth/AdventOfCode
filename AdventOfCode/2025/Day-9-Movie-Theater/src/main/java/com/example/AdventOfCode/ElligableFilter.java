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

}
