package com.hybrid.jms;

import com.hybrid.model.*;
import com.hybrid.sensor.VehicleSensorSimulator;
import javax.jms.JMSException;
import java.util.Map;
import java.util.concurrent.*;

public class AlertMonitor {
    private final Map<String, VehicleSensorSimulator> sensors;
    private final AlertProducer alertProducer;
    private ScheduledExecutorService scheduler;
    private boolean running;

    public AlertMonitor(Map<String, VehicleSensorSimulator> sensors) throws JMSException {
        this.sensors = sensors;
        this.alertProducer = new AlertProducer();
        this.running = false;
    }

    public void start() {
        if (running) return;

        running = true;
        scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(this::checkAllVehicles, 0, 5, TimeUnit.SECONDS);

        System.out.println("✅ Moniteur d'alertes démarré");
    }

    public void stop() {
        running = false;
        if (scheduler != null) {
            scheduler.shutdown();
        }
        alertProducer.close();
        System.out.println("⏹ Moniteur d'alertes arrêté");
    }

    private void checkAllVehicles() {
        for (VehicleSensorSimulator sensor : sensors.values()) {
            if (sensor.isActive()) {
                checkVehicle(sensor);
            }
        }
    }

    private void checkVehicle(VehicleSensorSimulator sensor) {
        VehicleData data = sensor.getCurrentData();
        BatteryStatus battery = data.getBattery();
        String vehicleId = data.getVehicleId();

        try {
            // Vérifier batterie critique
            if (battery.getElectricCharge() < 15) {
                AlertMessage alert = new AlertMessage(
                        vehicleId,
                        AlertMessage.AlertType.CRITICAL_BATTERY,
                        AlertMessage.Severity.CRITICAL,
                        String.format("Batterie critique: %.1f%%", battery.getElectricCharge())
                );
                alert.setLatitude(data.getLocation().getLatitude());
                alert.setLongitude(data.getLocation().getLongitude());
                alertProducer.sendAlert(alert);
            }
            // Vérifier batterie faible
            else if (battery.getElectricCharge() < 30) {
                AlertMessage alert = new AlertMessage(
                        vehicleId,
                        AlertMessage.AlertType.LOW_BATTERY,
                        AlertMessage.Severity.WARNING,
                        String.format("Batterie faible: %.1f%%", battery.getElectricCharge())
                );
                alertProducer.sendAlert(alert);
            }

            // Vérifier carburant
            if (battery.getFuelLevel() < 15) {
                AlertMessage alert = new AlertMessage(
                        vehicleId,
                        AlertMessage.AlertType.LOW_FUEL,
                        battery.getFuelLevel() < 10 ? AlertMessage.Severity.CRITICAL : AlertMessage.Severity.WARNING,
                        String.format("Carburant faible: %.1f%%", battery.getFuelLevel())
                );
                alertProducer.sendAlert(alert);
            }

        } catch (JMSException e) {
            System.err.println("❌ Erreur envoi alerte: " + e.getMessage());
        }
    }
}