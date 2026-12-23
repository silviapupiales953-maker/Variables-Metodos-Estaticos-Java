/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Boleto {
    // Variable normal: cada boleto tiene su propia película
    private String pelicula;

    // Variable STATIC: compartida por todos los boletos
    private static int totalVendidos = 0;

    // Constructor: se ejecuta cada vez que creas un boleto con "new"
    public Boleto(String pelicula) {
        this.pelicula = pelicula;
        totalVendidos++; // Suma 1 al contador compartido
    }

    // Método normal: devuelve la película de ese boleto en específico
    public String getPelicula() {
        return pelicula;
    }

    // Método STATIC: consulta el total sin necesidad de crear un objeto
    public static int getTotalVendidos() {
        return totalVendidos;
    }
}
