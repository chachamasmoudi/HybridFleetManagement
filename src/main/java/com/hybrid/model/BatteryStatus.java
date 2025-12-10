package com.hybrid.model;

import java.io.Serializable;

public class BatteryStatus implements Serializable {
    private static final long serialVersionUID = 1L;

    private double electricCharge;
    private double fuelLevel;
    private double temperature;

    public BatteryStatus() {}

    public BatteryStatus(double electricCharge, double fuelLevel, double temperature) {
        this.electricCharge = electricCharge;
        this.fuelLevel = fuelLevel;
        this.temperature = temperature;
    }

    // Getters et Setters
    public double getElectricCharge() { return electricCharge; }
    public void setElectricCharge(double electricCharge) { this.electricCharge = electricCharge; }

    public double getFuelLevel() { return fuelLevel; }
    public void setFuelLevel(double fuelLevel) { this.fuelLevel = fuelLevel; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public boolean needsAttention() {
        return electricCharge < 20 || fuelLevel < 15 || temperature > 45;
    }
}