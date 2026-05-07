package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class DescuentoInterino implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento Interino");
        double valorADescontar = valor * 0.16;
        return valor-valorADescontar;
    }

}
