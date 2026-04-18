package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ComprobanteSelector {

    @Inject
    ComprobantePDF pdf;

    @Inject
    ComprobanteFisico fisico;

    public Comprobante seleccionar(Pedido pedido) {
        if (pedido.getDestino() == null || pedido.getDestino().isEmpty()) {
            return fisico; 
        }
        return pdf; 
    }
}
