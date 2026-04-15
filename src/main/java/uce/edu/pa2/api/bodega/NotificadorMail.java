package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;

@ApplicationScoped  //Le dice que esta clase sera manejada/gestionada por el contenedor. Haciendo inversion de control
@Default
public class NotificadorMail implements Notificador {
    public void enviar(String correo, String mensaje) {
        System.out.println("Enviando Mail a: " + correo);
        System.out.println("Mensaje: " + mensaje);
    }
}


//Al dependency inyection: framework le delega la inyecta las instancias y creacion de objetos

