package com.orbitalstrike;

public enum NukeDensity {
    LOW(1.0),
    MEDIUM(2.0),
    HIGH(3.0);

    private final double multiplier;

    NukeDensity(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
