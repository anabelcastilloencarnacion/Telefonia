
package com.mycompany.telefonia;


public class Main {

    public static void main(String[] args) {

        Plan planBasico =
                new Plan(500, 10, 1000);

        Cliente cliente1 =
                new Cliente(
                        "Antonio",
                        "829-545-1254",
                        planBasico
                );

        Factura factura1 =
                new Factura(
                        cliente1,
                        600,
                        15
                );

        factura1.generarFactura();
    }
}