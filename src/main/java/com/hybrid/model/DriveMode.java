package com.hybrid.model;

public enum DriveMode {
    ELECTRIC_ONLY("Electric Only"),
    HYBRID("Hybrid"),
    FUEL_ONLY("Fuel Only"),
    REGENERATIVE_BRAKING("Regenerative Braking");

    private final String displayName;

    DriveMode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
