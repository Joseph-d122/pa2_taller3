package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService1 {

    @Inject
    NotificadorSelector notificadorSelector;

    @Inject
    ComprobanteSelector comprobanteSelector;

    public void registrar(Pedido pedido, PagoEstrategia estrategiaPago) {
        System.out.println("Registrando Pedido");
        
        estrategiaPago.realiza(pedido.getTotal());
        Comprobante comprobante = comprobanteSelector.seleccionar(pedido);
        comprobante.emitir(pedido);

        Notificador notificador = notificadorSelector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido.getCliente(), "Proceso completado.");

        System.out.println("Pedido finalizado con éxito.\n");
    }
}