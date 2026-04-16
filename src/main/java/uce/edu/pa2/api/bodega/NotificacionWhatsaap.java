package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificacionWhatsaap implements Notificador {
    @Override
    public void enviar(String contacto, String mensaje) {
        System.out.println("[WHATSAPP] Enviando a " + contacto + ": " + mensaje);
    }
}
