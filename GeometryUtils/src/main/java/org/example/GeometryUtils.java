package org.example;

public class GeometryUtils {

    private static final Double YARDS_PER_METER = 0.9144;

    public static Double metersToYards(double meters) {
        return meters/YARDS_PER_METER;
    }

    public static int areaComparison (double f1, double f2) {
        return (Double.compare(f1, f2));
    }

    public static Double toCentimeters(double value) {
        return value * 100;
    }

}
