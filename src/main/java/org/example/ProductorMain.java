package org.example;

import org.example.Productor;

import java.util.Scanner;

public class ProductorMain {
    public static void main(String[] args) {
        try (Productor prod = new Productor("hello"); // Uso de la clase Productor
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Introduce tu nombre: ");
            String nombre = sc.nextLine();

            while (true) {
                System.out.print("Introduce un número (o 'salir'): ");
                String input = sc.nextLine();
                if (input.equalsIgnoreCase("salir")) break;

                prod.enviarDato(nombre, Integer.parseInt(input)); // Llamada al método de la clase
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}