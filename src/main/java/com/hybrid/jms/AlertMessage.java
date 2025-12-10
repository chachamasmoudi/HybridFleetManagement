package com.hybrid.jms;

import java.io.Serializable;
import java.util.Date;

public class AlertMessage implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum AlertType {
        LOW_BATTERY, CRITICAL_BATTERY, LOW_FUEL, HIGH_TEMPERATURE
    }

    public enum Severity {
        INFO, WARNING, CRITICAL
    }

    private String vehicleId;
    private AlertType alertType;
    private Severity severity;
    private String message;
    private Date timestamp;
    private double latitude;
    private double longitude;

    public AlertMessage() {
        this.timestamp = new Date();
    }

    public AlertMessage(String vehicleId, AlertType alertType, Severity severity, String message) {
        this();
        this.vehicleId = vehicleId;
        this.alertType = alertType;
        this.severity = severity;
        this.message = message;
    }

    // Getters et Setters
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

    public AlertType getAlertType() { return alertType; }
    public void setAlertType(AlertType alertType) { this.alertType = alertType; }

    public Severity getSeverity() { return severity; }
    public void setSeverity(Severity severity) { this.severity = severity; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s: %s",
                vehicleId, alertType, severity, message);
    }
}