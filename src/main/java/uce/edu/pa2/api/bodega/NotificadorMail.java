package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorMail implements Notificador {
    @Override
    public void enviar(String correo, String mensaje) {
        System.out.println("[MAIL] Enviando a " + correo + ": " + mensaje);
    }
}