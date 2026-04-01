package org.example;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class Consumidor {
    private final String queueName;

    public Consumidor(String queueName) {
        this.queueName = queueName;
    }

    public void iniciarEscucha() throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(queueName, true, false, false, Map.of("x-queue-type", "quorum"));
        System.out.println(" [*] Esperando mensajes...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String mensaje = new String(delivery.getBody(), StandardCharsets.UTF_8); // [cite: 135]
            String[] partes = mensaje.split(":");
            if (partes.length == 2) {
                String nombre = partes[0];
                int numero = Integer.parseInt(partes[1]);
                System.out.println("El doble del número que he recibido de " + nombre + " es " + (numero * 2));
            }
        };

        channel.basicConsume(queueName, true, deliverCallback, consumerTag -> { }); // [cite: 137]
    }
}