package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobanteFisico implements Comprobante {
    @Override
    public void emitir(Pedido pedido) {
        System.out.println("Registrando pedido");
        System.out.println("Imprimiendo ticket en papel fisico...");
    }
}
