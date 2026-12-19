package com.example.AdventOfCode;

import java.util.List;

public class Rectangle {

    private final RedTile leftTop;
    private final RedTile rightBottom;
    private final RedTile rightTop;
    private final RedTile leftBottom;
    private boolean elligable = false;


    public Rectangle(RedTile pointOne, RedTile pointTwo) {
        this(
                new RedTile(
                        Math.min(pointOne.getX(), pointTwo.getX()),
                        Math.min(pointOne.getY(), pointTwo.getY())
                ),
                new RedTile(
                        Math.max(pointOne.getX(), pointTwo.getX()),
                        Math.max(pointOne.getY(), pointTwo.getY())
                ),
                new RedTile(
                        Math.max(pointOne.getX(), pointTwo.getX()),
                        Math.min(pointOne.getY(), pointTwo.getY())
                ),
                new RedTile(
                        Math.min(pointOne.getX(), pointTwo.getX()),
                        Math.max(pointOne.getY(), pointTwo.getY())
                )
        );
    }

    private Rectangle(RedTile pointOne, RedTile pointTwo, RedTile pointThree, RedTile pointFour) {
        leftTop = pointOne;
        rightBottom = pointTwo;
        rightTop = pointThree;
        leftBottom = pointFour;
    }

    public long calculateRectangleSpan() {
        AreaCalculator areaCalculator = new AreaCalculator();
        return areaCalculator.calculateRectangle(leftTop, rightBottom);
    }

    public boolean isInsidePolygon(List<RedTile> redTileList) {
        return pointIsInsidePolygon(leftTop, redTileList)
                && pointIsInsidePolygon(rightTop, redTileList)
                && pointIsInsidePolygon(leftBottom, redTileList)
                && pointIsInsidePolygon(rightBottom, redTileList)
                && !hasPolygonEdgeCrossingRectangle(redTileList);
    }

    private boolean hasPolygonEdgeCrossingRectangle(List<RedTile> redTileList) {

        for (RedTile current : redTileList) {
            RedTile next = current.getNextRedTile();

            // Vertical polygon edge
            if (current.getX() == next.getX()) {
                boolean crossesX =
                        current.getX() > leftTop.getX()
                                && current.getX() < rightTop.getX();

                boolean crossesY =
                        Math.max(Math.min(current.getY(), next.getY()), leftTop.getY())
                                < Math.min(Math.max(current.getY(), next.getY()), leftBottom.getY());

                if (crossesX && crossesY) {
                    return true;
                }
            }

            // Horizontal polygon edge
            if (current.getY() == next.getY()) {
                boolean crossesY =
                        current.getY() > leftTop.getY()
                                && current.getY() < leftBottom.getY();

                boolean crossesX =
                        Math.max(Math.min(current.getX(), next.getX()), leftTop.getX())
                                < Math.min(Math.max(current.getX(), next.getX()), rightTop.getX());

                if (crossesX && crossesY) {
                    return true;
                }
            }
        }

        return false;
    }


    public boolean isOnConnectingLines(RedTile point) {
        if (onTopLine(point)) {
            return true;
        }
        if (onBottomLine(point)) {
            return true;
        }
        if (onLeftLine(point)) {
            return true;
        }
        if (onRightLine(point)) {
            return true;
        }
        return false;
    }

    private boolean onTopLine (RedTile point) {
        return point.getY() == leftTop.getY() && point.getY() == rightTop.getY() && point.getX() >= leftTop.getX() && point.getX() <= rightTop.getX();
    }

    private boolean onBottomLine(RedTile point) {
        return point.getY() == leftBottom.getY() && point.getY() == rightBottom.getY() && point.getX() >= leftBottom.getX() &&  point.getX() <= rightBottom.getX();
    }

    private boolean onLeftLine(RedTile point) {
        return point.getX() == leftTop.getX() && point.getX() == leftBottom.getX() && point.getY() >= leftTop.getY() && point.getY() <= leftBottom.getY();
    }

    private boolean onRightLine(RedTile point) {
        return point.getX() == rightTop.getX() && point.getX() == rightBottom.getX() && point.getY() >= rightTop.getY() && point.getY() <= rightBottom.getY();
    }

    public boolean pointIsOnGreenTileLine(RedTile point, List<RedTile> redTileList) {

        for(RedTile current : redTileList) {
            RedTile next = current.getNextRedTile();

            if (current.getX() == next.getX() && current.getY() != next.getY()) {
                if (onSameVerticalLine(point,current,next)) {
                    return true;
                }
            }
            if (current.getY() == next.getY() && current.getX() != next.getX()) {
                if (onSameHorizontalLine(point,current,next)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean onSameHorizontalLine(RedTile point, RedTile current, RedTile next){
        if (point.getY() != next.getY() || point.getY() != current.getY()) {
            return false;
        }
        return (point.getX() >= current.getX() && point.getX() <= next.getX()) | (point.getX() <= current.getX() && point.getX() >= next.getX());
    }

    private boolean onSameVerticalLine(RedTile point, RedTile current, RedTile next){
        if (point.getX() != next.getX() || point.getX() != current.getX()) {
            return false;
        }
        return ((point.getY() >= current.getY() && point.getY() <= next.getY()) | (point.getY() <= current.getY() && point.getY() >= next.getY()));
    }

    public boolean pointIsInsidePolygon( RedTile point, List<RedTile> redTileList) {

        // Boundary points are considered inside
        if (pointIsOnGreenTileLine(point, redTileList)) {
            return true;
        }

        boolean inside = false;

        for (RedTile current : redTileList) {
            RedTile next = current.getNextRedTile();

            boolean intersects = intersectsImaginaryHorizontalLine(point,current,next);

            if (intersects) {

                double yDifferenceToPoint = point.getY() - current.getY();
                double totalYDistance = next.getY() - current.getY();
                double yDifPercentage = yDifferenceToPoint / totalYDistance;
                double xDifferenceToPoint = point.getX() - current.getX();
                double movedXSpot = yDifPercentage * xDifferenceToPoint;
                double intersectionX = movedXSpot + current.getX();
                /*
                 Check if the new intersection point is on the right side of a point,
                 because we make straight horizonal line to the RIGHT
                 */
                if (intersectionX > point.getX()) {
                    inside = !inside;
                }
            }
        }

        return inside;
    }

    private boolean intersectsImaginaryHorizontalLine(RedTile point, RedTile current, RedTile next) {
        return (current.getY() > point.getY()) != (next.getY() > point.getY());
    }

    public void setElligable(boolean elligable) {
        this.elligable  = elligable;
    }
    public boolean isElligable() {
        return elligable;
    }

}
