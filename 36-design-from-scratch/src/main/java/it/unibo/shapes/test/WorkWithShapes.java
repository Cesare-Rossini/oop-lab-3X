package it.unibo.shapes.test;

import it.unibo.shapes.impl.*;

public class WorkWithShapes {
    public void main() {
        final Circle circle = new Circle(10);
        final Triangle triangle = new Triangle(5.0, 3.0, new double[] {5.0, 4.0, 3.0});
        final Rectangle rectangle = new Rectangle (10.0, 15.0);
        final Square square = new Square (7.0);

        IO.println(circle.calcArea() + "  " + circle.calcPerimeter());
        IO.println(triangle.calcArea() + " " + triangle.calcPerimeter());
        IO.println(rectangle.calcArea() + " " + rectangle.calcPerimeter());
        IO.println(square.calcArea() + " " + square.calcPerimeter());
    }
}
