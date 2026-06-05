package com.codesmells.demo.unfair_enumeration;

import com.codesmells.demo.unfair_enumeration.common.ShapeType;

public class UnfairEnumerationSmelly {

    public double calculateArea(ShapeType shapeType) {
        switch (shapeType) {
            case CIRCLE:
                return 3.14 * 5 * 5;
            case RECTANGLE:
                return 10 * 20;
            case TRIANGLE:
                return 0.5 * 10 * 20;
            default:
                throw new IllegalArgumentException();
        }
    }

    public void draw(ShapeType shapeType) {
        switch (shapeType) {
            case CIRCLE:
                System.out.println("Drawing circle");
                break;
            case RECTANGLE:
                System.out.println("Drawing rectangle");
                break;
            case TRIANGLE:
                System.out.println("Drawing triangle");
                break;
        }
    }

    public String getDescription(ShapeType shapeType) {
        switch (shapeType) {
            case CIRCLE:
                return "Round shape";
            case RECTANGLE:
                return "Four-sided shape";
            case TRIANGLE:
                return "Three-sided shape";
            default:
                throw new IllegalArgumentException();
        }
    }
}
