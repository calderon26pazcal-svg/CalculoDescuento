/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;
import java.util.Scanner;
/**
 *
 * @author USUARIO}
 */
public class CalculoDescuento {

    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el monto total: ");
        double montoTotal = scanner.nextDouble();

        double descuentoPorDefecto = calcularDescuento(montoTotal);
        double totalConDescuentoPorDefecto = montoTotal - descuentoPorDefecto;
        System.out.println("\n--- Descuento por defecto (10%) ---");
        System.out.println("Valor del descuento: $" + descuentoPorDefecto);
        System.out.println("Monto final a pagar: $" + totalConDescuentoPorDefecto);

        System.out.print("\nIngrese el porcentaje de descuento deseado: ");
        double porcentajeDescuento = scanner.nextDouble();
        double descuentoPersonalizado = calcularDescuento(montoTotal, porcentajeDescuento);
        double totalConDescuentoPersonalizado = montoTotal - descuentoPersonalizado;
        System.out.println("\n--- Descuento personalizado (" + porcentajeDescuento + "%) ---");
        System.out.println("Valor del descuento: $" + descuentoPersonalizado);
        System.out.println("Monto final a pagar: $" + totalConDescuentoPersonalizado);
        
        scanner.close();
    }
}