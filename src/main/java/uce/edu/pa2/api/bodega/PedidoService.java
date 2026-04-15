package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    private final NotificadorMail n1;

    // Inyección por constructor (recomendada)
    @Inject
    public PedidoService(NotificadorMail n1) {
        this.n1 = n1;
    }

    public void registrar(Pedido pedido) {
        System.out.println("Registrando pedido...");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos...");

        // USAMOS la instancia inyectada por el contenedor, NO creamos una nueva
        n1.enviar(pedido.getProducto(), "Se ha creado un pedido para ser atendido");

    }
}
