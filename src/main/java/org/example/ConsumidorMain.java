package org.example;

import org.example.Consumidor;

public class ConsumidorMain {
    public static void main(String[] args) {
        try {
            Consumidor cons = new Consumidor("hello"); // Uso de la clase Consumidor
            cons.iniciarEscucha(); // El consumidor se queda escuchando asíncronamente [cite: 131]
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}