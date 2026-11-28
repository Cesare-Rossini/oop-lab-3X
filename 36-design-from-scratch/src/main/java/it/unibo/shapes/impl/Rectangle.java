package it.unibo.shapes.impl;

import it.unibo.shapes.api.Polygon;

public class Rectangle implements Polygon{

    private static final int RECTANGLE_EDGE_COUNT = 4;

    private final double shortEdge;
    private final double longEdge;

    public Rectangle(final double shortEdge, final double longEdge) {
        this.shortEdge = shortEdge;
        this.longEdge = longEdge;
    }

    @Override
    public int getEdgeCount() {
        return RECTANGLE_EDGE_COUNT;
    }

    @Override
    public double calcArea() {
        return this.longEdge * this.shortEdge;
    }

    @Override
    public double calcPerimeter() {
        return 2 * (this.shortEdge + this.longEdge);
    }
}
