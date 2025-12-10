package com.hybrid.sensor;

import com.hybrid.model.*;
import java.util.Random;

public class VehicleSensorSimulator {
    private final String vehicleId;
    private final Random random;
    private boolean active;

    public VehicleSensorSimulator(String vehicleId) {
        this.vehicleId = vehicleId;
        this.random = new Random();
        this.active = false;
    }

    public void startMonitoring() {
        this.active = true;
        System.out.println("🚗 Véhicule " + vehicleId + " - Monitoring démarré");
    }

    public void stopMonitoring() {
        this.active = false;
        System.out.println("⏹ Véhicule " + vehicleId + " - Monitoring arrêté");
    }

    public boolean isActive() {
        return active;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public VehicleData getCurrentData() {
        VehicleData data = new VehicleData(vehicleId);

        // Données simulées
        double batteryLevel = 20 + random.nextDouble() * 80; // 20-100%
        double fuelLevel = 10 + random.nextDouble() * 90;    // 10-100%
        double temperature = 20 + random.nextDouble() * 30;  // 20-50°C

        BatteryStatus battery = new BatteryStatus(batteryLevel, fuelLevel, temperature);

        // Position aléatoire autour de Tunis
        double lat = 36.8 + (random.nextDouble() - 0.5) * 0.2;
        double lon = 10.18 + (random.nextDouble() - 0.5) * 0.2;
        Location location = new Location(lat, lon);

        data.setBattery(battery);
        data.setLocation(location);

        return data;
    }
}