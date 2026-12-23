/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Pedido {
    private double subtotal;

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Clase estática anidada
    public static class CalculadoraImpuestos {
        private static final double IVA_ECUADOR = 0.15;

        // Método estático con el 15% por defecto
        public static double calcularTotalConIva(double subtotal) {
            return subtotal + (subtotal * IVA_ECUADOR);
        }

        // Sobrecarga con porcentaje de IVA ajustable por parámetro (ej. 15 para 15%)
        public static double calcularTotalConIva(double subtotal, double porcentajeIva) {
            return subtotal + (subtotal * (porcentajeIva / 100.0));
        }
    }

    // Método main para probar en NetBeans
    public static void main(String[] args) {
        Pedido miPedido = new Pedido(100.00);

        double totalEcuador = Pedido.CalculadoraImpuestos.calcularTotalConIva(miPedido.getSubtotal());
        double totalPersonalizado = Pedido.CalculadoraImpuestos.calcularTotalConIva(miPedido.getSubtotal(), 12.0);

        System.out.println("Total con IVA 15% (Ecuador): $" + totalEcuador);
        System.out.println("Total con IVA personalizado (12%): $" + totalPersonalizado);
    }
}

