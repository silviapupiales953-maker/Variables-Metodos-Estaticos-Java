/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Conversor {

    // Sobrecarga 1: Temperatura (Celsius a Fahrenheit) usando double
    public static double convertir(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // Sobrecarga 2: Distancia (metros a kilómetros) usando int
    public static double convertir(int metros) {
        return metros / 1000.0;
    }

    // Método main para probar en NetBeans sin instanciar la clase
    public static void main(String[] args) {
        double tempF = Conversor.convertir(25.5); // Llama al método double
        double distKm = Conversor.convertir(1500); // Llama al método int

        System.out.println("25.5 °C equivalen a: " + tempF + " °F");
        System.out.println("1500 metros equivalen a: " + distKm + " km");
    }
}

