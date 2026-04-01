package org.example;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class Productor implements AutoCloseable {
    private final String queueName;
    private final Connection connection;
    private final Channel channel;

    public Productor(String queueName) throws Exception {
        this.queueName = queueName;
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost"); // [cite: 76, 81]
        this.connection = factory.newConnection(); // [cite: 77]
        this.channel = connection.createChannel(); // [cite: 78, 83]
        // Declaración idempotente de la cola [cite: 90, 128]
        this.channel.queueDeclare(queueName, true, false, false, Map.of("x-queue-type", "quorum"));
    }

    public void enviarDato(String nombre, int numero) throws Exception {
        String mensaje = nombre + ":" + numero;
        channel.basicPublish("", queueName, null, mensaje.getBytes(StandardCharsets.UTF_8)); // [cite: 89, 91]
        System.out.println(" [x] Enviado '" + mensaje + "'");
    }

    @Override
    public void close() throws Exception {
        channel.close();
        connection.close(); // [cite: 85]
    }
}