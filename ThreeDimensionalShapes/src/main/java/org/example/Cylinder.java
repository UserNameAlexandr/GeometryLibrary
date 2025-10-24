package org.example;

public class Cylinder  extends TdFigure{

    private Double radius;
    private Double height;

    public Cylinder(Double radius, Double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public Double getVolumeOfFigure() {
        return 2 * radius * Math.PI * height;
    }
}
