package uce.edu.pa2.api.cine;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorCine {
    public void enviarConfirmacion(String correo, String mensaje) {
        System.out.println("Enviando confirmación de entrada a: " + correo);
        System.out.println("Mensaje: " + mensaje);
    }
}