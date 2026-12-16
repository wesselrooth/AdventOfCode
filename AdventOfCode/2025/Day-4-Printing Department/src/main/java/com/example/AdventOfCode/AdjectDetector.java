package com.example.AdventOfCode;

public class AdjectDetector {

    public boolean adjectAbove(Grid grid,Icon icon) {
        if (icon.getY() == 0) {
            return false;
        }
        Row rowAbove = grid.getRow(icon.getY() - 1 );
        Icon iconAbove = rowAbove.getItem(icon.getX());
        return iconAbove.getSymbol().equals("@");
    }

    public boolean adjectAboveRight(Grid grid, Icon icon) {
        if (icon.getY() == 0) {
            return false;
        }
        Row rowAbove = grid.getRow(icon.getY() - 1 );
        if (icon.getX() + 1 >= rowAbove.getRowContent().size()) {
            return false;
        }
        Icon aboveRight = rowAbove.getItem(icon.getX() + 1);
        if (aboveRight.getSymbol().equals("@")){
            return true;
        }


        return false;
    }

    public boolean adjectRight(Grid grid, Icon icon) {
        Row row = grid.getRow(icon.getY());
        if (icon.getX() + 1 >= row.getRowContent().size()) {
            return false;
        }
        Icon iconRight = row.getItem(icon.getX() + 1);
        return iconRight.getSymbol().equals("@");
    }

    public boolean adjectRightBelow(Grid grid, Icon icon) {
        if (icon.getY() + 1 >= grid.getRows().size()) {
            return false;
        }

        Row nextRow = grid.getRow(icon.getY() + 1);
        if (icon.getX() + 1 >= grid.getRows().size()) {
            return false;
        }
        Icon iconBelowRight = nextRow.getItem(icon.getX() + 1);
        return iconBelowRight.getSymbol().equals("@");
    }

    public boolean adjectBelow(Grid grid, Icon icon) {
        if (icon.getY() + 1 >= grid.getRows().size()) {
            return false;
        }

        Row nextRow = grid.getRow(icon.getY() + 1);
        Icon iconBelow = nextRow.getItem(icon.getX());
        return iconBelow.getSymbol().equals("@");
    }

    public boolean adjectBelowLeft(Grid grid, Icon icon) {
        if (icon.getY() + 1 >= grid.getRows().size()) {
            return false;
        }

        Row nextRow = grid.getRow(icon.getY() + 1);
        if (icon.getX() == 0 ) {
            return false;
        }
        Icon belowLeft = nextRow.getItem(icon.getX() -1);
        return belowLeft.getSymbol().equals("@");
    }

    public boolean adjectLeft(Grid grid, Icon icon) {
        Row row = grid.getRow(icon.getY());
        if (icon.getX() == 0 ) {
            return false;
        }
        Icon iconLeft = row.getItem(icon.getX() -1);
        return iconLeft.getSymbol().equals("@");
    }

    public boolean adjectLeftAbove(Grid grid, Icon icon) {
        if (icon.getY() == 0) {
            return false;
        }
        Row rowAbove = grid.getRow( icon.getY() - 1);
        if (icon.getX() == 0 ) {
            return false;
        }
        Icon iconLeftAbove = rowAbove.getItem(icon.getX() -1);
        return iconLeftAbove.getSymbol().equals("@");
    }

}
