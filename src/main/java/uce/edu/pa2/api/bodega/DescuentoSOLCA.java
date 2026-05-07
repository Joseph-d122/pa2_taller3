package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(4) //registra en el contenedor 4 ultimo, por lo que se ejecutará primero
public class DescuentoSOLCA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando SOLCA");
        double valorADescontar = valor * 0.20;
        return valor-valorADescontar;
        //return valor * 1.05; 
    }

}
