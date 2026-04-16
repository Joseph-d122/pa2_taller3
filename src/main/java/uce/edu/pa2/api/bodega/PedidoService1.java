package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

//@Unremovable
@ApplicationScoped
public class PedidoService1 {

    private final NotificadorMail mail;
    private final NotificadorSMS sms;
    private final NotificacionWhatsaap whatsapp;

    @Inject
    public PedidoService1(NotificadorMail mail, NotificadorSMS sms, NotificacionWhatsaap whatsapp) {
        this.mail = mail;
        this.sms = sms;
        this.whatsapp = whatsapp;
    }

    public void registrar(Pedido pedido) {
        System.out.println("--- Procesando Pedido ---");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: $" + pedido.getTotal());

        if (pedido.getTotal() > 120) {
            String mensaje = "Su pedido supera los $120 y será atendido prioritariamente";
            mail.enviar(pedido.getDestino(), mensaje);
        } else if (pedido.getTotal() >= 50) {
            String mensaje = "Su pedido ha sido registrado correctamente (Rango $50-$120)";
            sms.enviar(String.valueOf(pedido.getTelefono()), mensaje);
        } else {
            String mensaje = "Su pedido es menor a $50 y será atendido en breve";
            whatsapp.enviar(String.valueOf(pedido.getTelefono()), mensaje);
        }
        System.out.println("Guardado en la base de datos con éxito.\n");
    }
}