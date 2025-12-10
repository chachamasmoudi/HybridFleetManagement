package com.hybrid.sensor;

public class TestSensorSimulator {

    public static void main(String[] args) {
        System.out.println("=== Test du Simulateur de Capteurs ===\n");

        // Créer 3 véhicules de test
        VehicleSensorSimulator vehicle1 = new VehicleSensorSimulator("HYBRID-001");
        VehicleSensorSimulator vehicle2 = new VehicleSensorSimulator("HYBRID-002");
        VehicleSensorSimulator vehicle3 = new VehicleSensorSimulator("HYBRID-003");

        // Démarrer le monitoring
        vehicle1.startMonitoring();
        vehicle2.startMonitoring();
        vehicle3.startMonitoring();

        // Laisser tourner pendant 30 secondes
        try {
            System.out.println("\n Monitoring en cours pendant 30 secondes...\n");

            // Afficher l'état toutes les 5 secondes
            for (int i = 0; i < 6; i++) {
                Thread.sleep(5000);
                System.out.println("\n--- État à " + (i * 5) + "s ---");
                System.out.println(vehicle1.getCurrentData());
                System.out.println(vehicle2.getCurrentData());
                System.out.println(vehicle3.getCurrentData());
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Arrêter le monitoring
        System.out.println("\n Arrêt du monitoring...");
        vehicle1.stopMonitoring();
        vehicle2.stopMonitoring();
        vehicle3.stopMonitoring();

        System.out.println("\n Test terminé!!!!");
        System.exit(0);
    }
}
