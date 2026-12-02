package model;

import java.util.Arrays;
import java.util.Comparator;

public class ShapeModel {

    private final Shape[] shapes;

    public ShapeModel() {
        shapes = new Shape[] {
            new Rectangle("Red", 4, 5),
            new Rectangle("Blue", 6, 4),
            new Triangle("Green", 6, 4),
            new Triangle("Yellow", 5, 6),
            new Circle("Red", 3),
            new Circle("Blue", 4),
            new Rectangle("Green", 7, 2),
            new Triangle("Red", 5, 4),
            new Circle("Yellow", 2),
            new Rectangle("Purple", 6, 6)
        };
    }

    // Return a copy of the original array
    public Shape[] getShapes() {
        return shapes.clone();
    }

    // Calculate total area
    public double calculateTotalArea() {
        double totalArea = 0;

        for (Shape shape : shapes) {
            totalArea += shape.calcArea();
        }

        return totalArea;
    }

    // Calculate area by shape type
    public double calculateAreaByType(Class<?> shapeType) {
        double totalArea = 0;

        for (Shape shape : shapes) {
            if (shape.getClass() == shapeType) {
                totalArea += shape.calcArea();
            }
        }

        return totalArea;
    }

    // Sort shapes by area
    public Shape[] sortByArea() {
        Shape[] sortedShapes = shapes.clone();

        Comparator<Shape> areaComparator =
                new Comparator<Shape>() {

            @Override
            public int compare(Shape first, Shape second) {
                return Double.compare(
                        first.calcArea(),
                        second.calcArea());
            }
        };

        Arrays.sort(sortedShapes, areaComparator);

        return sortedShapes;
    }

    // Sort shapes by color
    public Shape[] sortByColor() {
        Shape[] sortedShapes = shapes.clone();

        Comparator<Shape> colorComparator =
                new Comparator<Shape>() {

            @Override
            public int compare(Shape first, Shape second) {
                return first.getShapeColor()
                        .compareTo(second.getShapeColor());
            }
        };

        Arrays.sort(sortedShapes, colorComparator);

        return sortedShapes;
    }
}