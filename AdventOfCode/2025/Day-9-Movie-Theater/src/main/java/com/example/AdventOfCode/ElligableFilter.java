package com.example.AdventOfCode;

import java.util.List;

public class ElligableFilter {

    public static List<Rectangle> setElligableWhenAllCornerPointsAreOnAGreenTileLine(List<Rectangle> input, List<RedTile> pointList) {
        List<Rectangle> elligableList = input.stream().filter(Rectangle::isElligable).toList();
        for(Rectangle rectangle : input) {
            if (rectangle.isElligable()) {
                continue;
            }

            int count = 0;
            if (rectangle.pointIsOnGreenTileLine(rectangle.getLeftTop(), pointList)){
                count++;
            } else {
                // points needs to be at least inside another elligable rectangle
                for (Rectangle elligableRectangle : elligableList) {
                    if (elligableRectangle.pointExistsInsideSquare(rectangle.getLeftTop()) ){
                        count++;
                    }
                }

            }
            if (rectangle.pointIsOnGreenTileLine(rectangle.getRightTop(), pointList)){
                count++;
            } else {
                // points needs to be at least inside another elligable rectangle
                for (Rectangle elligableRectangle : elligableList) {
                    if (elligableRectangle.pointExistsInsideSquare(rectangle.getRightTop()) ){
                        count++;
                    }
                }
            }
            if (rectangle.pointIsOnGreenTileLine(rectangle.getRightBottom(), pointList)){
                count++;
            } else {
                // points needs to be at least inside another elligable rectangle
                for (Rectangle elligableRectangle : elligableList) {
                    if (elligableRectangle.pointExistsInsideSquare(rectangle.getRightBottom()) ){
                        count++;
                    }
                }
            }
            if (rectangle.pointIsOnGreenTileLine(rectangle.getLeftBottom(), pointList)){
                count++;
            } else {
                // points needs to be at least inside another elligable rectangle
                for (Rectangle elligableRectangle : elligableList) {
                    if (elligableRectangle.pointExistsInsideSquare(rectangle.getLeftBottom()) ){
                        count++;
                    }
                }
            }
            if (count==4) {
                rectangle.setElligable(true);
            } else {
                rectangle.setElligable(false);
            }

        }
        return input;
    }
}
