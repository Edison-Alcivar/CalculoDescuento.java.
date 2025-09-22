
package seman_14;

public class Seman_14 {

    /**
     * Calcula el descuento basado en el monto total y un porcentaje dado.
     * @param montoTotal El monto original de la compra.
     * @param porcentajeDescuento El porcentaje de descuento a aplicar.
     * @return El valor del descuento.
     */
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return (porcentajeDescuento / 100) * montoTotal;
    }

    /**
     * Método sobrecargado: aplica un descuento fijo del 10%.
     * @param montoTotal El monto original de la compra.
     * @return El valor del descuento (10%).
     */
    public static double calcularDescuento(double montoTotal) {
        final double DESCUENTO_POR_DEFECTO = 10.0;
        return calcularDescuento(montoTotal, DESCUENTO_POR_DEFECTO);
    }

    public static void main(String[] args) {
        // Ejemplo 1: con descuento por defecto
        double compra1 = 250.0;
        double descuento1 = calcularDescuento(compra1);
        double totalPagar1 = compra1 - descuento1;

        // Ejemplo 2: con descuento personalizado del 15%
        double compra2 = 500.0;
        double descuento2 = calcularDescuento(compra2, 15.0);
        double totalPagar2 = compra2 - descuento2;

        // Mostrar resultados
        System.out.println("== DETALLE DE COMPRAS ==");
        
        System.out.println("\nCompra 1 (Descuento por defecto 10%):");
        System.out.printf("Monto original: $%.2f\n", compra1);
        System.out.printf("Descuento: $%.2f\n", descuento1);
        System.out.printf("Total a pagar: $%.2f\n", totalPagar1);

        System.out.println("\nCompra 2 (Descuento personalizado 15%):");
        System.out.printf("Monto original: $%.2f\n", compra2);
        System.out.printf("Descuento: $%.2f\n", descuento2);
        System.out.printf("Total a pagar: $%.2f\n", totalPagar2);
    }
}