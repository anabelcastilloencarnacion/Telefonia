
package com.mycompany.telefonia;


public class Main {

    public static void main(String[] args) {

        Plan planBasico =
                new Plan(570, 12, 1000);

        Cliente cliente1 =
                new Cliente(
                        "Anabel",
                        "829-547-1244",
                        planBasico
                );

        Factura factura1 =
                new Factura(
                        cliente1,
                        400,
                        11
                );

        factura1.generarFactura();
    }
}