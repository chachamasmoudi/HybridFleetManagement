package com.hybrid.dashboard;

import com.hybrid.jms.*;
import com.hybrid.sensor.VehicleSensorSimulator;
import javax.jms.JMSException;
import java.util.*;

public class SimpleConsoleDashboard {

    public static void main(String[] args) {
        System.out.println("\n=====================================");
        System.out.println("   DASHBOARD MONITORING - FLOTTE");
        System.out.println("=====================================\n");

        try {
            // Démarrer ActiveMQ d'abord !
            System.out.println("⚠️  ASSUREZ-VOUS QU'ACTIVEMQ EST DÉMARRÉ:");
            System.out.println("   cd C:\\Users\\masmo\\Downloads\\activemq\\apache-activemq-5.19.1\\bin");
            System.out.println("   activemq.bat console\n");

            System.out.println("Appuyez sur Entrée quand ActiveMQ est démarré...");
            new Scanner(System.in).nextLine();

            // Initialiser les véhicules
            System.out.println("\n🚗 Initialisation des véhicules...");
            Map<String, VehicleSensorSimulator> sensors = new HashMap<>();

            String[] vehicleIds = {"HYBRID-001", "HYBRID-002", "HYBRID-003"};
            for (String id : vehicleIds) {
                VehicleSensorSimulator sensor = new VehicleSensorSimulator(id);
                sensor.startMonitoring();
                sensors.put(id, sensor);
                System.out.println("   ✅ " + id + " - Prêt");
            }

            // Initialiser le système d'alertes
            System.out.println("\n📡 Initialisation JMS...");
            AlertConsumer consumer = new AlertConsumer();
            AlertMonitor monitor = new AlertMonitor(sensors);

            // Démarrer le monitoring
            System.out.println("\n▶️  Démarrage du monitoring...");
            monitor.start();

            System.out.println("\n✅ SYSTÈME ACTIF!");
            System.out.println("   - 3 véhicules monitorés");
            System.out.println("   - Alertes toutes les 5 secondes");
            System.out.println("   - ActiveMQ sur localhost:61616");
            System.out.println("\n📝 Les alertes apparaîtront automatiquement...");

            // Attendre 30 secondes
            System.out.println("\n⏳ Monitoring pendant 30 secondes...");
            for (int i = 0; i < 30; i++) {
                Thread.sleep(1000);
                System.out.print(".");
                if ((i + 1) % 10 == 0) System.out.println(" " + (i + 1) + "s");
            }

            // Arrêter
            System.out.println("\n\n⏹ Arrêt du système...");
            monitor.stop();
            consumer.close();

            for (VehicleSensorSimulator sensor : sensors.values()) {
                sensor.stopMonitoring();
            }

            // Résumé
            System.out.println("\n📊 RÉSUMÉ:");
            System.out.println("   Alertes reçues: " + consumer.getReceivedAlerts().size());

            if (!consumer.getReceivedAlerts().isEmpty()) {
                System.out.println("\n📋 DERNIÈRES ALERTES:");
                int count = 1;
                for (AlertMessage alert : consumer.getReceivedAlerts()) {
                    if (count > 5) break;
                    System.out.println("   " + count + ". " + alert);
                    count++;
                }
            }

            System.out.println("\n✅ Test terminé avec succès!");

        } catch (Exception e) {
            System.err.println("\n❌ ERREUR: " + e.getMessage());
            System.err.println("\nVérifiez que:");
            System.err.println("1. ActiveMQ est démarré (activemq.bat console)");
            System.err.println("2. Le port 61616 est libre");
            e.printStackTrace();
        }
    }
}