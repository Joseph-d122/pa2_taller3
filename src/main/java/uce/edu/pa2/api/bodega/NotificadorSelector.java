package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class NotificadorSelector {
    @Inject
    private NotificadorMail mail;
    @Inject
    private NotificadorSMS sms;
    @Inject
    private NotificacionWhatsaap whatsapp;


    public Notificador seleccionar(double total) {
        if (total > 120) {
            return mail;
        } else if (total >= 50 && total <= 120) {
            return sms;
        }else if(total <50){
            return whatsapp;
        }
        return null;
    }
}
