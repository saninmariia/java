package model;

public class Triangle extends Shape {

    private final double base;
    private final double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return base * height / 2.0;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Base: " + base
                + ", Height: " + height
                + String.format(", Area: %.2f", calcArea());
    }
}