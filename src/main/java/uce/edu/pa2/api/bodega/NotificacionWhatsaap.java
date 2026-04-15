package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;

@ApplicationScoped  //Le dice que esta clase sera manejada/gestionada por el contenedor. Haciendo inversion de control
@Default

public class NotificacionWhatsaap implements Notificador {
    public void enviar(String contacto, String mensaje) {
        System.out.println("Enviando WhatsApp a: " + contacto);
        System.out.println("Mensaje: " + mensaje);
    }
}
