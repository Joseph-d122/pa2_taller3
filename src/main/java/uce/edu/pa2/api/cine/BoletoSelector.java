package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BoletoSelector {
    @Inject
    GeneradorQR qr;
    @Inject
    GeneradorFisico fisico;

    public GeneradorBoleto seleccionar(String tipoPago) {
        if ("tarjeta".equalsIgnoreCase(tipoPago)) {
            return qr; 
        }
        return fisico;
    }
}