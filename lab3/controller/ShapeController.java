package controller;

import model.ShapeModel;
import model.Rectangle;
import model.Triangle;
import model.Circle;
import view.ShapeView;

public class ShapeController {

    private final ShapeModel model;
    private final ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {

        // Display original dataset
        view.displayTitle("Original Shapes");
        view.displayShapes(model.getShapes());

        // Calculate total area
        view.displayTitle("Total Area");
        view.displayArea(
                "All shapes",
                model.calculateTotalArea());

        // Calculate area by shape type
        view.displayTitle("Area by Shape Type");

        view.displayArea(
                "Rectangles",
                model.calculateAreaByType(Rectangle.class));

        view.displayArea(
                "Triangles",
                model.calculateAreaByType(Triangle.class));

        view.displayArea(
                "Circles",
                model.calculateAreaByType(Circle.class));

        // Sort by area
        view.displayTitle("Shapes Sorted by Area");
        view.displayShapes(model.sortByArea());

        // Sort by color
        view.displayTitle("Shapes Sorted by Color");
        view.displayShapes(model.sortByColor());
    }
}