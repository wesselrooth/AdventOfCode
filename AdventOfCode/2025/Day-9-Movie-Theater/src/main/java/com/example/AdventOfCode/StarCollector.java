package com.example.AdventOfCode;

import com.example.AdventOfCode.helper.InputLoader;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;

public class StarCollector {

    public long partOne(String fileName) throws IOException, URISyntaxException {
        InputLoader loader = new InputLoader();
        List<RedTile> redTileList = loader.loadInputToRedTileList(fileName);

        AreaCalculator areaCalculator = new AreaCalculator();
        List<Rectangle> rectangleList = areaCalculator.generateRectangleList(redTileList);

        rectangleList.sort(Comparator.comparingDouble((Rectangle area) -> area.calculateRectangleSpan()).reversed());

        return rectangleList.getFirst().calculateRectangleSpan();
    }

    public long partTwo(String fileName) throws IOException, URISyntaxException {
        final InputLoader loader = new InputLoader();
        final List<RedTile> redTileList = loader.loadInputToRedTileList(fileName);
        final AreaCalculator areaCalculator = new AreaCalculator();
        List<Rectangle> elligableRectangleList = areaCalculator.generateRectangleList(redTileList);

        int originalRectangleListSize = 0;

        do {
            originalRectangleListSize = elligableRectangleList.size();

            elligableRectangleList = ElligableFilter.removeRectangleWhichContainsRedTiles(elligableRectangleList, redTileList);

            elligableRectangleList = ElligableFilter.removeRectangleWherePointsAreNotOnAGreenTileLine(elligableRectangleList, redTileList);


        } while(originalRectangleListSize != elligableRectangleList.size());

        elligableRectangleList.sort(Comparator.comparingDouble((Rectangle area) -> area.calculateRectangleSpan()).reversed());

        return elligableRectangleList.getFirst().calculateRectangleSpan();
    }
}
