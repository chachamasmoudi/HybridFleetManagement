package com.hybrid.model;

import java.io.Serializable;
import java.util.Date;

public class VehicleData implements Serializable {
    private static final long serialVersionUID = 1L;

    private String vehicleId;
    private Location location;
    private BatteryStatus battery;
    private Date timestamp;

    public VehicleData() {
        this.timestamp = new Date();
    }

    public VehicleData(String vehicleId) {
        this();
        this.vehicleId = vehicleId;
    }

    // Getters et Setters
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    public BatteryStatus getBattery() { return battery; }
    public void setBattery(BatteryStatus battery) { this.battery = battery; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}