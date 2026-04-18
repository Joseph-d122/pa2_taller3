package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePDF implements Comprobante {
    @Override
    public void emitir(Pedido pedido) {

        System.out.println("Generando PDF digital para: " + pedido.getDestino());
    }
}
