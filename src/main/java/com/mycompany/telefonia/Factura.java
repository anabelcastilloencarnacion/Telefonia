package com.mycompany.telefonia;

public class Factura {

    private Cliente cliente;
    private int minutosUsados;
    private int datosUsados;

    public Factura(Cliente cliente,
                   int minutosUsados,
                   int datosUsados) {

        this.cliente = cliente;
        this.minutosUsados = minutosUsados;
        this.datosUsados = datosUsados;
    }

    public double calcularTotal() {

        Plan plan = cliente.getPlan();

        double total = plan.getPrecioMensual();

        if (minutosUsados > plan.getMinutosIncluidos()) {

            int excesoMinutos =
                    minutosUsados - plan.getMinutosIncluidos();

            total += excesoMinutos * 2;
        }

        if (datosUsados > plan.getDatosGB()) {

            int excesoDatos =
                    datosUsados - plan.getDatosGB();

            total += excesoDatos * 100;
        }

        return total;
    }

    public void generarFactura() {

        System.out.println("===== FACTURA =====");
        System.out.println("Cliente: "
                + cliente.getNombre());

        System.out.println("Telefono: "
                + cliente.getNumeroTelefonico());

        System.out.println("Minutos usados: "
                + minutosUsados);

        System.out.println("Datos usados: "
                + datosUsados + " GB");

        System.out.println("Monto total: RD$ "
                + calcularTotal());
    }
}