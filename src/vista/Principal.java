/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Boleto;

/**
 *
 * @author Dell
 */
public class Principal {
    public static void main(String[] args) {
        // Creamos 3 objetos de tipo Boleto
        Boleto b1 = new Boleto("Avengers");
        Boleto b2 = new Boleto("Intensamente");
        Boleto b3 = new Boleto("Spider-Man");

        // Llamamos al método STATIC usando directamente el nombre de la clase
        System.out.println("Total boletos vendidos: " + Boleto.getTotalVendidos());
    }
}
