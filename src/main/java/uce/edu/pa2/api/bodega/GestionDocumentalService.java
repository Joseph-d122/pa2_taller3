package uce.edu.pa2.api.bodega;

import java.util.Comparator;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GestionDocumentalService {

    @Inject
    AlmacenamientoEstrategia storage; 

    //@Inject 
    //Instance<AlmacenamientoEstrategia> extensiones;

    public void procesar(String archivo) {
        System.out.println("PROCESANDO SOLICITUD DE CARGA");
        System.out.println("Archivo: " + archivo);
        storage.guardar(archivo);
        /*extensiones.stream()
        .sorted(Comparator.comparingInt(this::getPriority).reversed()).forEach(e -> e.guardar(archivo)); */
    }

    /* private int getPriority(Object o) {
        Priority p = o.getClass().getAnnotation(Priority.class);
        return (p != null) ? p.value() : 0;
    } */
}
