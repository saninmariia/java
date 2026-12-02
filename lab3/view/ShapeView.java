package view;

import model.Shape;

public class ShapeView {

    // Display section title
    public void displayTitle(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    // Display all shapes
    public void displayShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            shape.draw();
        }
    }

    // Display calculated area
    public void displayArea(String description, double area) {
        System.out.printf("%s: %.2f%n", description, area);
    }
}