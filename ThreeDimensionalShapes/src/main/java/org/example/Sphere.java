package org.example;

public class Sphere extends TdFigure {

    private Double radius;

    public Sphere(Double radius) {
        this.radius = radius;
    }

    @Override
    public Double getVolumeOfFigure() {
        return 4/3*Math.PI*Math.pow(radius, 3);
    }
}
