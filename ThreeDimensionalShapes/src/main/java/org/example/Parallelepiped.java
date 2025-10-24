package org.example;

public class Parallelepiped extends TdFigure{

    private Double a;
    private Double b;
    private Double c;

    public  Parallelepiped(Double a, Double b, Double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public Double getVolumeOfFigure() {
        return a*b*c;
    }
}
