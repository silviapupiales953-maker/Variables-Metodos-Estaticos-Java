/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Contador {
    // Atributo estático compartido por todas las instancias
    private static int totalInstancias = 0;

    // Constructor: aumenta el contador cada vez que se crea un objeto
    public Contador() {
        totalInstancias++;
    }

    // Método estático para consultar el total
    public static int getTotalInstancias() {
        return totalInstancias;
    }

    // Método main para probar en NetBeans
    public static void main(String[] args) {
        Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();

        System.out.println("Total de objetos creados: " + Contador.getTotalInstancias());
    }
}
