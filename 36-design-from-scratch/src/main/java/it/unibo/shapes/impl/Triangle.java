package it.unibo.shapes.impl;

import it.unibo.shapes.api.Polygon;

public class Triangle implements Polygon{
    private static final int TRIANGLE_EDGE_NUMBER = 3;

    private final double base;
    private final double height;
    private final double[] edges;

    public Triangle(final double base, final double height, final double[] edges) {
        this.base = base;
        this.height = height;
        this.edges = edges;
    }

    @Override
    public int getEdgeCount() {
        return TRIANGLE_EDGE_NUMBER;
    }

    @Override
    public double calcArea() {
        return this.base * this.height;
    }

    @Override
    public double calcPerimeter() {
        return edges[0] + edges[1] + edges[2];
    }
}
