package com.hybrid.jms;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;
import java.util.ArrayList;
import java.util.List;

public class AlertConsumer implements MessageListener {
    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String QUEUE_NAME = "FLEET_ALERTS";

    private Connection connection;
    private Session session;
    private MessageConsumer consumer;
    private List<AlertMessage> receivedAlerts;

    public AlertConsumer() throws JMSException {
        this.receivedAlerts = new ArrayList<>();
        initializeConnection();
    }

    private void initializeConnection() throws JMSException {
        System.setProperty("org.apache.activemq.SERIALIZABLE_PACKAGES", "*");
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(BROKER_URL);
        connection = factory.createConnection();
        connection.start();

        session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        Destination destination = session.createQueue(QUEUE_NAME);
        consumer = session.createConsumer(destination);
        consumer.setMessageListener(this);

        System.out.println("✅ Consommateur JMS initialisé");
    }

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof ObjectMessage) {
                ObjectMessage objMessage = (ObjectMessage) message;
                AlertMessage alert = (AlertMessage) objMessage.getObject();

                receivedAlerts.add(alert);
                System.out.println("📥 Alerte reçue: " + alert);

                if (alert.getSeverity() == AlertMessage.Severity.CRITICAL) {
                    System.out.println("🚨🚨 ALERTE CRITIQUE! 🚨🚨");
                }
            }
        } catch (JMSException e) {
            System.err.println("❌ Erreur réception: " + e.getMessage());
        }
    }

    public List<AlertMessage> getReceivedAlerts() {
        return new ArrayList<>(receivedAlerts);
    }

    public void close() {
        try {
            if (consumer != null) consumer.close();
            if (session != null) session.close();
            if (connection != null) connection.close();
            System.out.println("✅ Consommateur fermé");
        } catch (JMSException e) {
            System.err.println("❌ Erreur fermeture: " + e.getMessage());
        }
    }
}