package it.unibo.shapes.impl;

import java.lang.Math;

public class Circle {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calcArea() {
        return Math.pow(this.radius * Math.PI, 2.0);
    }

    public double calcPerimeter() {
        return 2 * Math.PI * this.radius;
    }
}
