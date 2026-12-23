package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Calculates the volume of Earth in cubic kilometers and cubic miles.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class EarthVolume {

    public static void main(String[] args) {

        double radiusKm = 6378;
        double kmToMiles = 1.0 / 1.6;

        double radiusMiles = radiusKm * kmToMiles;

        double volumeKm = (4.0 / 3.0) * Math.PI
                * radiusKm * radiusKm * radiusKm;

        double volumeMiles = (4.0 / 3.0) * Math.PI
                * radiusMiles * radiusMiles * radiusMiles;

        System.out.println("Earth's volume in cubic kilometers: " + volumeKm);
        System.out.println("Earth's volume in cubic miles: " + volumeMiles);
    }
}