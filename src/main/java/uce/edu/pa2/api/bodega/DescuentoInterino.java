package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoInterino implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento Interino");
        double valorADescontar = valor * 0.16;
        return valor-valorADescontar;
    }

}
