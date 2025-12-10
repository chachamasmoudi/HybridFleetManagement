package com.hybrid.jms;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class AlertProducer {
    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "FLEET_ALERTS";

    private Connection connection;
    private Session session;
    private MessageProducer producer;

    public AlertProducer() throws JMSException {
        initializeConnection();
    }

    private void initializeConnection() throws JMSException {
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
        connection = factory.createConnection();
        connection.start();

        session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        Destination destination = session.createQueue(QUEUE_NAME);
        producer = session.createProducer(destination);
        producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

        System.out.println("✅ Producteur JMS initialisé");
    }

    public void sendAlert(AlertMessage alert) throws JMSException {
        System.setProperty("org.apache.activemq.SERIALIZABLE_PACKAGES", "*");
        ObjectMessage message = session.createObjectMessage(alert);
        producer.send(message);
        System.out.println("📤 Alerte envoyée: " + alert);
    }

    public void close() {
        try {
            if (producer != null) producer.close();
            if (session != null) session.close();
            if (connection != null) connection.close();
            System.out.println("✅ Producteur fermé");
        } catch (JMSException e) {
            System.err.println("❌ Erreur fermeture: " + e.getMessage());
        }
    }
}