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
        List<Rectangle> rectangleList = areaCalculator.generateRectangleList(redTileList);

        long startElligableRectangleCount = 0;
        long endElligableRectangleCount = 0;
        rectangleList = rectangleList.stream().filter(r -> !r.containsRedTile(redTileList)).toList();

        do {
            startElligableRectangleCount = rectangleList.stream().filter(Rectangle::isElligable).count();
            rectangleList = ElligableFilter.setElligableWhenAllCornerPointsAreOnAGreenTileLine(rectangleList, redTileList);

            endElligableRectangleCount = rectangleList.stream().filter(Rectangle::isElligable).count();

        } while(startElligableRectangleCount != endElligableRectangleCount);

        List<Rectangle> resultList = rectangleList.stream().filter(Rectangle::isElligable).sorted(Comparator.comparingDouble(Rectangle::calculateRectangleSpan)).toList();

        return resultList.getLast().calculateRectangleSpan();
    }
}
